import random

def play_game():
    choices = ["rock", "paper", "scissors"]
    
    for round_num in range(1, 6):
        print(f"Round {round_num} of 5")
        user_choice = input("Enter rock, paper, or scissors: ").lower()
        
        if user_choice not in choices:
            print("Invalid choice. You lose this round by default")
            
        computer_choice = random.choice(choices)
        print(f"The computer chose: {computer_choice}")
        
        if user_choice == computer_choice:
            print("It's a tie!")
        elif (user_choice == "rock" and computer_choice == "scissors") or (user_choice == "paper" and computer_choice == "rock") or (user_choice == "scissors" and computer_choice == "paper"):
            print("You win! 🎉")
        else:
            print("The computer wins! 🤖")          
    print("Game over!")
play_game()
