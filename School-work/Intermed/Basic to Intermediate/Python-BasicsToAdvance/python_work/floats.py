# Python calls any number with a decimal point as a float
print(0.1 + 0.1)
print(0.2 + 0.2)
print(2 * 0.1)
print(2 * 0.2)

## Extreme or Imp Cases:
print(0.2 + 0.1) #prints => 0.300...4
print(3 * 0.1)
# Python tries to find a way to represent the result as precisely as possible, which is sometimes difficult given how computers have to represent numbers internally

# When you divide any two numbers, even if they are integers that result in a whole number, you’ll always get a float

print(4 / 2)
print(1 + 2.0)
# Note if u add integer and float you will still get a FLOAT!!
print(2 * 3.0)
print(3.0 ** 2)
# Note a change here, so Inegers < Floats
print(3 ** 2)

## Next Common New Features -> numbers.py