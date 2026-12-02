# dusty sled

- crates, tanks, boxes, bins labeled with ID

- elves provide list of each container's ID

- elves recall having many apparatuses, gizmos and contraptions

- find the three most common ID's - these should map to apparatuses, gizmos, and contraptions

## requirements

- find the product of the three most common IDs

## design

- inventory class

  - stores IDs
  
  - sorts IDs
  
  - provides inventory data

- procedure class

  - creates the inventory object and adds the IDs to it
  
  - finds the top 3 IDs from the inventory

## inventory class

- id's stored as list

- count of each unique id is calculated in O(n) time via hash map

- 

ids: 1, 1, 2, 1, 3

id count:

1: 3
2: 1
3: 1

### alternatives

- store id's in priority queue
