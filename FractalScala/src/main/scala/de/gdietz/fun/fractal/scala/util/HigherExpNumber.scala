package de.gdietz.fun.fractal.scala.util

trait HigherExpNumber[X <: HigherExpNumber[X]]
  extends HigherNumber[X] {
  self: X =>

  def exp: X

  def sin: X
  def cos: X
  def sinh: X
  def cosh: X

  def tan: X = sin / cos
  def tanh: X = sinh / cosh

}
