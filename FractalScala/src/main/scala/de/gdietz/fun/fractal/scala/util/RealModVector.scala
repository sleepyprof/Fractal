package de.gdietz.fun.fractal.scala.util

trait RealModVector[+X <: RealModVector[X]]
  extends OptNormedNumber {
  self: X =>

  @inline def unary_+ : X = this
  def unary_- : X

  def *(r: Double): X
  @inline final def *:(r: Double): X = this * r

  def /(r: Double): X = this * (1.0 / r)

  def zero: X

}
