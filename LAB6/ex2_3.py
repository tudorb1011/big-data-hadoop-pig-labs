import csv

class MedicalReasoningBot:
    def __init__(self, csv_filepath):
        self.rules = self.load_rules(csv_filepath)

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
        if disease not in self.rules:
            return "Disease not found in my database."
            
        rule = self.rules[disease]
        param = rule['Parameter']
        
        categories = {
            'Below Normal': abs(current_value - rule['BelowNormal']),
            'Normal': abs(current_value - rule['Normal']),
            'Warning': abs(current_value - rule['Warning']),
            'Emergency': abs(current_value - rule['Emergency'])
        }
        
        closest_state = min(categories, key=categories.get)
        return f"Based on a {param} level of {current_value}, the status for {disease.capitalize()} is: {closest_state.upper()}"

    def run_bot_scenario(self):
        print("Hello! I am the Smart Health Environment Bot.")
        print("I can evaluate environmental factors for 10 different conditions.")
        
        while True:
            print("\nAvailable conditions:", ", ".join([d.capitalize() for d in self.rules.keys()]))
            user_disease = input("Which condition are you checking? (or type 'quit' to exit): ").lower().strip()
            
            if user_disease == 'quit':
                print("Goodbye! Stay healthy.")
                break
                
            if user_disease not in self.rules:
                print("I don't have rules for that condition. Please pick one from the list.")
                continue
                
            param = self.rules[user_disease]['Parameter']
            try:
                user_val = float(input(f"What is the current {param} level? "))
                result = self.evaluate_condition(user_disease, user_val)
                print(f"{result}")
            except ValueError:
                print("Please enter a valid number for the parameter.")

if __name__ == "__main__":
    bot = MedicalReasoningBot('diseases.csv')
    if bot.rules:
        bot.run_bot_scenario()