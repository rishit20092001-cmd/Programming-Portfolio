#These next lines give us the values of the required coeffecients and constants
a = int(input("enter the value of the coeffecient of x^2: "))
b = int(input("enter the value of the coeffecient of x:" ))
c = int(input("enter the value of the constant term"))
#The discriminant is required to find the nature of the roots
discriminant = b*b - 4*a*c
#these if and elif statements check the nature of the roots and also find the solutions
if discriminant == 0:
  soln = (-b)/(2*a)
  print(f"The quadratic eqn has only one real solution which is {soln}")

elif discriminant < 0:
  print("There is no real solution")

elif discriminant > 0:
  soln1 = (-b + discriminant**0.5)/(2*a)
  soln2 = (-b - discriminant**0.5)/(2*a)
  print(f"There are 2 solutions {soln1} & {soln2}")
