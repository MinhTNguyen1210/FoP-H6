package h06.problems;

import fopbot.Direction;
import h06.world.DirectionVector;
import h06.world.World;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.awt.Point;

import static org.tudalgo.algoutils.student.Student.crash;

/**
 * An iterative implementation of a maze solver. The solver uses the left-hand rule to find a path from the start to
 * the end of the maze.
 *
 * @author Nhan Huynh
 */
@DoNotTouch
public class MazeSolverIterative implements MazeSolver {

    /**
     * Constructs an iterative maze solver.
     */
    @DoNotTouch
    public MazeSolverIterative() {
    }

    @StudentImplementationRequired
    @Override
    public DirectionVector nextStep(World world, Point p, DirectionVector d) {
        if (!world.isBlocked(p,d.rotate270())) {
            return d.rotate270();
        } else if (!world.isBlocked(p,d)) {
            return d;
        } else if (!world.isBlocked(p, d.rotate90())) {
            return d.rotate90();
        } else {
            return d.rotate90().rotate90();
        }
    }

    @StudentImplementationRequired
    @Override
    public int numberOfSteps(World world, Point s, Point e, DirectionVector d) {

            int step = 0;
            Point currentPoint = s;
            DirectionVector d1 = d;
            while (!currentPoint.equals(e)) {
                d1 = nextStep(world,currentPoint,d1);
                currentPoint = d1.getMovement(currentPoint);
                step++;
            }
            return step +1;

    }

    @StudentImplementationRequired
    @Override
    public Point[] solve(World world, Point s, Point e, DirectionVector d) {
        int step = numberOfSteps(world, s, e, d);
        Point[] path = new Point[step];
        Point currentPoint = s;
        step = 0;
        DirectionVector d1 = d;
        while (!currentPoint.equals(e)) {
            path[step] = currentPoint;
            d1 = nextStep(world,currentPoint,d1);
            currentPoint = d1.getMovement(currentPoint);
            step++;
        }
        path[path.length -1] = currentPoint;
        return path;
    }
}
