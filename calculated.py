def calculator():
    print("=== Simple Calculator ===")
    print("Operations: +, -, *, /")
    print("Type 'quit' to exit\n")

    while True:
        # Get first number
        num1_input = input("Enter first number: ")
        if num1_input.lower() == "quit":
            print("Goodbye!")
            break

        # Get second number
        num2_input = input("Enter second number: ")
        if num2_input.lower() == "quit":
            print("Goodbye!")
            break

        # Validate numeric input
        try:
            num1 = float(num1_input)
            num2 = float(num2_input)
        except ValueError:
            print("Invalid input. Please enter numeric values.\n")
            continue

        # Get operation
        operation = input("Enter operation (+, -, *, /): ").strip()

        # Perform calculation
        if operation == "+":
            result = num1 + num2
            print(f"Result: {num1} + {num2} = {result}\n")
        elif operation == "-":
            result = num1 - num2
            print(f"Result: {num1} - {num2} = {result}\n")
        elif operation == "*":
            result = num1 * num2
            print(f"Result: {num1} * {num2} = {result}\n")
        elif operation == "/":
            if num2 == 0:
                print("Error: Division by zero is not allowed.\n")
            else:
                result = num1 / num2
                print(f"Result: {num1} / {num2} = {result}\n")
        else:
            print(f"Unknown operation '{operation}'. Please use +, -, *, or /.\n")


if __name__ == "__main__":
    calculator()
