import re
from os import path
from datetime import date
def generate_report():
    critical_Words = ["CRITICAL", "ERROR", "FAILED LOGIN"]
    word_count = {}
    newFile = f"security_alerts_{date.today()}.txt"
    try:
        # file = open("server.log","r")
        # print(file.read())
        # file.close()
        # with open("server.log","r") as file:
        #     for line in file:
        #         for keyword in critical_Words:
        #             if keyword in line:
        #                 word_count[keyword] = word_count.get(keyword,0) + 1

        with open("server.log","r") as file,open(newFile,"a") as resultFile:
            for line in file:
                match = re.search(r"ERROR|CRITICAL|FAILED LOGIN",line)
                if match:
                    word_count[match.group()] = word_count.get(match.group(),0) + 1
                    resultFile.write(line)
    except FileNotFoundError:
        print("file not found")
    finally:
        print(word_count)
        if(path.exists(newFile)):
            print(path.getsize(newFile))
        else:
            print("no file is created")
    

generate_report()
    

