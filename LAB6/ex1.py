class Factor(object):
    def __init__(self, f_id, name, status, time):
        self.FID = f_id
        self.Name = name
        self.Status = status
        self.Time = time

    def Show(self):
        print(f"Factor {self.Name}: Status={self.Status}, Time={self.Time}")

class Person(Factor):
    def __init__(self, f_id, name, status, time, habit, location):
        super(Person, self).__init__(f_id, name, status, time)
        self.Habit = habit
        self.Location = location

    def Move(self): pass
    def GetIn(self): pass
    def GetOut(self): pass
    def Use(self): pass

class HomeAppliance(Factor):
    def __init__(self, f_id, name, status, time, location, effect_level):
        super(HomeAppliance, self).__init__(f_id, name, status, time)
        self.Location = location
        self.EffectLevel = effect_level

    def SetStatus(self, status):
        self.Status = status

class Environment(Factor):
    def __init__(self, f_id, name, status, time, temp, humidity, illumination, noise):
        super(Environment, self).__init__(f_id, name, status, time)
        self.Temperature = temp
        self.Humidity = humidity
        self.Illumination = illumination
        self.Noise_level = noise

    def GetEnvironmentInfo(self):
        return f"Temp: {self.Temperature}, Humidity: {self.Humidity}"

class Internal(Environment):
    def __init__(self, f_id, name, status, time, temp, humidity, illumination, noise, size):
        super(Internal, self).__init__(f_id, name, status, time, temp, humidity, illumination, noise)
        self.Size = size

    def GetEnvironmentFromApplianceEffect(self): pass

class Weather(Environment):
    def __init__(self, f_id, name, status, time, temp, humidity, illumination, noise, level):
        super(Weather, self).__init__(f_id, name, status, time, temp, humidity, illumination, noise)
        self.Level = level

    def SetEffect(self, effect): pass

class VirtualSpace(object):
    def __init__(self, size, location):
        self.Size = size
        self.Location = location
        self.factors = []

    def add_factor(self, factor):
        self.factors.append(factor)

    def Show(self): pass
    def GetEvent(self): pass

class DBConnection(object):
    def __init__(self, connection_string):
        self.ConnectionString = connection_string

    def Read(self): pass
    def Write(self): pass
    def Close(self): pass

class Reasoning(object):
    def __init__(self, db_connection, ref_smart_home):
        self.dbConnection = db_connection
        self.refSmartHome = ref_smart_home

    def GetCases(self): pass
    def DoReasoning(self): pass
    def CaseMatching(self): pass
    def GetEnvironmentInfo(self): pass