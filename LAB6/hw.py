import csv
import re
import speech_recognition as sr
import pyttsx3

class VoiceMedicalReasoningBot:
    def __init__(self, csv_filepath):
        self.rules = self.load_rules(csv_filepath)
        
        self.engine = pyttsx3.init()
        
        self.recognizer = sr.Recognizer()

    def speak(self, text):
        print(f"Bot: {text}")
        self.engine.say(text)
        self.engine.runAndWait()

    def listen(self):
        with sr.Microphone() as source:
            print("Listening...")
            self.recognizer.adjust_for_ambient_noise(source, duration=0.2)
            try:
                audio = self.recognizer.listen(source, timeout=5, phrase_time_limit=5)
                text = self.recognizer.recognize_google(audio).lower()
                print(f"You said: {text}")
                return text
            except sr.WaitTimeoutError:
                return ""
            except sr.UnknownValueError:
                print("Bot: [Could not understand audio]")
                return ""
            except sr.RequestError as e:
                print(f"Bot: Could not request results; {e}")
                return ""

    def load_rules(self, filepath):
        rules = {}
        try:
            with open(filepath, mode='r') as file:
                reader = csv.DictReader(file)
                for row in reader:
                    disease = row['Disease'].lower()
                    rules[disease] = {
                        'Parameter': row['Parameter'],
                        'BelowNormal': float(row['BelowNormal']),
                        'Normal': float(row['Normal']),
                        'Warning': float(row['Warning']),
                        'Emergency': float(row['Emergency'])
                    }
        except FileNotFoundError:
            print(f"Error: Could not find {filepath}. Please create it first.")
        return rules

    def evaluate_condition(self, disease, current_value):
        """Evaluates the parameter value against the rules."""
        rule = self.rules[disease]
        param = rule['Parameter']
        
        categories = {
            'Below Normal': abs(current_value - rule['BelowNormal']),
            'Normal': abs(current_value - rule['Normal']),
            'Warning': abs(current_value - rule['Warning']),
            'Emergency': abs(current_value - rule['Emergency'])
        }
        
        closest_state = min(categories, key=categories.get)
        return f"Based on a {param} level of {current_value}, the status for {disease} is {closest_state}."

    def extract_number(self, text):
        match = re.search(r'\d+(\.\d+)?', text)
        if match:
            return float(match.group())
        return None

    def run_voice_bot_scenario(self):
        self.speak("Hello! I am the Smart Health Environment Voice Bot.")
        
        while True:
            self.speak("Which condition are you checking? Or say quit to exit.")
            user_speech = self.listen()
            
            if "quit" in user_speech or "exit" in user_speech:
                self.speak("Goodbye! Stay healthy.")
                break
                
            if not user_speech:
                continue
            
            found_disease = None
            for d in self.rules.keys():
                if d in user_speech:
                    found_disease = d
                    break
                    
            if not found_disease:
                self.speak("I don't have rules for that condition. Let's try again.")
                continue
                
            param = self.rules[found_disease]['Parameter']
            self.speak(f"What is the current {param} level?")
            
            val_text = self.listen()
            if not val_text:
                self.speak("I didn't catch the value. Let's start over.")
                continue
                
            user_val = self.extract_number(val_text)
            
            if user_val is not None:
                result = self.evaluate_condition(found_disease, user_val)
                self.speak(result)
            else:
                self.speak("I couldn't understand the number. Let's try again.")

if __name__ == "__main__":
    bot = VoiceMedicalReasoningBot('diseases.csv')
    if bot.rules:
        bot.run_voice_bot_scenario()