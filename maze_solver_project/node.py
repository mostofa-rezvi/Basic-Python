"""
@Info
@ClassName: Node
@Description: Represents a node in the A* search algorithm for maze solving.
@Author: Ratul Sikder
@Email: ratulsikder.dev@gmail.com
"""


class Node:
    """
    Attributes:
        pos (tuple): (row, column).
        dir (str): Movement.
        g (int): Actual Cost.
        h (int): Huristic Cost.
        f (int): The total cost (g + h).
    """

    def __init__(self, pos, dir, g, h, parent=None, action=""):
        self.pos = pos
        self.dir = dir
        self.g = g
        self.h = h
        self.f = g + h
        self.parent = parent
        self.action = action

    # Stored in priority queue for heapq
    def __lt__(self, other):
        return self.f < other.f
