# These are the question and answer lists
mathques_list = ["What is i^4 equal to","What is the slope of the line parallel to y=3x+2","In a right triangle, if sides are 3 and 4, what is the hypotenuse?","simplify sqrt(-1)","What is the next number in the sequence 2,4,8,16,?",]
mathans_list = ["1", "3", "5", "i", "32"]

compsciques_list = ["What is the binary for the number 5","What is 7 MOD 3","What is the name for a true or false variable","What is the abbreviation for central processing unit","Are integers decimals or whole numbers",]
compscians_list = ["101", "1", "boolean", "cpu", "whole numbers"]

# This function is the actual quiz
def examprep(subject):
  score = 0
  ans_num = 0

  if subject == "math":
    current_ques = mathques_list
    current_ans = mathans_list
  elif subject == "comp sci":
    current_ques = compsciques_list
    current_ans = compscians_list

  # This loop runs the quiz and calculates the score
  for x in current_ques:
    print(x)
    user_ans = input("Enter the answer: ").lower()

    if user_ans == current_ans[ans_num]:
      score += 1
      print("Correct!")
    else:
      print("Incorrect!")
    ans_num += 1

  print(f"You got a {score} out of 5 on the practice quiz.")

  if score == 5:
    print("You got a perfect score! You are ready for the test.")
  elif score >= 3 and score < 5:
    print("You should be fine on the quiz if you just revise the topics.")
  else:
    print("You need to study for the quiz.")


subject_choice = ""
while subject_choice != "math" and subject_choice != "comp sci":
  subject_choice = input(
      "Enter the subject you want to be tested on (math or comp sci): "
  ).lower()
  if subject_choice != "math" and subject_choice != "comp sci":
    print("Invalid input. Please try again.")

examprep(subject_choice)
