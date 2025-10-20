"""
@Info
@Assignment: Maze Solver using A* Algorithm with Movement Constraints
@Course: MITE 436
@Author: Ratul Sikder
@Roll: 2506102
@Email: ratulsikder.dev@gmail.com
"""

import numpy as np
import matplotlib.pyplot as plt
import heapq
import json
from matplotlib.collections import LineCollection
from rich.console import Console
from rich.panel import Panel
from rich.text import Text
from Maze import Maze

console = Console()


def main():
    selected_maze = "maze_3"
    maze = Maze(selected_maze)
    maze.print_maze_info()

    heuristic_type = "manhattan"  # 'euclidean'  'manhattan'

    result = maze.solve_maze(heuristic_type)
    if result[0]:
        path, exploration_steps = result
        console.print("\n [bold green]Path found![/bold green]")
        maze.print_heuristics_table(heuristic_type)
        maze.visualize_solution(path, exploration_steps)
    else:
        console.print(" [bold red]No path found.[/bold red]")


if __name__ == "__main__":
    main()
