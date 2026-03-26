package de.gdietz.fun.fractal.scala.util

trait HigherRealModInvertibleNumber[+X <: HigherRealModInvertibleNumber[X]]
  extends HigherRealModNumber[X] {
  self: X =>

  def inverse: X

  def /:(r: Double): X = inverse * r

}
