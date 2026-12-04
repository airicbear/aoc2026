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

## part 2

- rearrange program to maximize distance

i.e.,rybryb -> rrbbyy

### part 2 design

```
0,0->6
0,5->5
0,4->4
0,3->3
0,2->2
0,1->1

1,1->6
1,0->5
1,5->4
1,4->3
1,3->2
1,2->1

2,2->6
2,1->5
2,0->4
2,5->3
2,4->2
2,3->1

3,3->6
3,2->5
3,1->4
3,0->3
3,5->2
3,4->1

4,4->6
4,3->5
4,2->4
4,1->3
4,0->2
4,5->1

5,5->6
5,4->5
5,3->4
5,2->3
5,1->2
5,0->1
```

```
0: [0, 5, 4, 3, 2, 1]
1: [1, 0, 5, 4, 3, 2]
2: [2, 1, 0, 5, 4, 3]
3: [3, 2, 1, 0, 5, 4]
4: [4, 3, 2, 1, 0, 5]
5: [5, 4, 3, 2, 1, 0]
```

```
calculatePriority(A)
    distances = calculateDistances(A)

    priority = [ ]
    pq = PriorityQueue[ ], compare (b, a)

    for entry in distances
        pq add entry
        
    while pq not empty
        priority add pq.poll()
    
    return priority
```

```
calculateDistances(A)
    distances = { }
    
    for B in waypoints
        distances[B] = calculateDistance(A, B)
        
    return distances
```

```
optimize(program)
    waypoint = 'r'
    programWaypointCount = calculateProgramWaypointCount(program)

    waypoint = findNext(waypoint, programWaypointCount)
```
