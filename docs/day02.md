# fulminating farmland

- robot following waypoints

- how far will the robot travel?

- six colors:

  - (r)ed
  - (o)range
  - (y)ellow
  - (g)reen
  - (b)lue
  - (v)iolet

- repeats in order

  ```
  roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv...
  ```
  
- example pattern: `obbvb`

## requirements

- find total distance of a given pattern/program

## design

- robot class

    - runProgram
    
    - track distance traveled
    
- runner class

    - create robot and run the program
