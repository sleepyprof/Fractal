package de.gdietz.fun.fractal.scala.util

trait HigherRingNumber[X <: HigherRingNumber[X]]
  extends Vector[X] with HigherRealModNumber[X] {
  self: X =>

  def isUnit: Boolean

  def *(x: X): X

  def unit: X

  def sqr: X = this * this
  def cube: X = this * sqr

  def inverseOption: Option[X]

  @inline final def inverseOrError: X =
    inverseOption.getOrElse(
      throw new IllegalArgumentException("This number is not invertible"))

  def pow(n: Int): X = n match {
    case 2 => sqr
    case 3 => cube
    case -1 => inverseOrError
    case 1 => this
    case 0 => unit
    case n if n < 0 => inverseOrError.pow(-n)
    case n if n % 3 == 0 => cube.pow(n / 3)
    case n if n % 2 == 0 => sqr.pow(n / 2)
    case _ => this * sqr.pow((n - 1) / 2)
  }

  @inline def **(n: Int): X = pow(n)

}
