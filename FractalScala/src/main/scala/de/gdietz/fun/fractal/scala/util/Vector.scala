package de.gdietz.fun.fractal.scala.util

trait Vector[X <: Vector[X]]
  extends RealModVector[X] with NormedNumber {
  self: X =>

  def +(x: X): X
  def -(x: X): X = this + (-x)

}
