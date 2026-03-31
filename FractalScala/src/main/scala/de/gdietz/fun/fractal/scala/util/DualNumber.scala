package de.gdietz.fun.fractal.scala.util

import de.gdietz.fun.fractal.util.ComplexNumberFormatter
import de.gdietz.fun.fractal.util.Coordinate
import de.gdietz.util.NumberFormatHelper

import java.text.NumberFormat
import scala.language.implicitConversions

sealed trait OptDualNumber
  extends SummonableOptHigherNumber[OptDualNumber, DualNumber]
    with Product with Serializable {

  override def none: OptDualNumber = NoDualNumber
  override def zero: DualNumber = DualNumber.zero
  override def unit: DualNumber = DualNumber.one

  def toRealVector: RealVector2

}

object OptDualNumber {

  def apply(x: Double, y: Double = 0.0): OptDualNumber =
    DualNumber(x, y)

  val none: OptDualNumber = NoDualNumber


  implicit def doubleToOptDualNumber(x: Double): OptDualNumber =
    DualNumber(x)

  implicit def optRealToOptDualNumber(x: OptReal): OptDualNumber =
    x match {
      case Real(x) => DualNumber(x)
      case _ => NoDualNumber
    }

  implicit def coordinateToOptDualNumber(c: Coordinate): OptDualNumber =
    DualNumber(c.getX, c.getY)

}


case class DualNumber(x: Double, y: Double = 0.0)
  extends OptDualNumber
    with SomeHigherNumber[OptDualNumber, DualNumber]
    with HigherExpNumber[DualNumber] {

  override def isZero: Boolean = x == 0.0 && y == 0.0

  override def isUnit: Boolean = x == 1.0 && y == 0.0

  def absSqr: Double = x * x

  @inline def abs: Double = Math.sqrt(absSqr)

  override def normSqr: Double = x * x + y * y

  override def unary_- : DualNumber = DualNumber(-x, -y)

  override def +(r: Double): DualNumber = DualNumber(x + r, y)

  override def +(c: DualNumber): DualNumber = DualNumber(x + c.x, y + c.y)

  override def -(r: Double): DualNumber = DualNumber(x - r, y)

  override def -:(r: Double): DualNumber = DualNumber(r - x, -y)

  override def -(c: DualNumber): DualNumber = DualNumber(x - c.x, y - c.y)

  override def *(r: Double): DualNumber = DualNumber(r * x, r * y)

  override def *(c: DualNumber): DualNumber = DualNumber(x * c.x, x * c.y + y * c.x)

  override def inverse: DualNumber = {
    DualNumber(1.0 / x, -y / x / x)
  }

  override def /(r: Double): DualNumber = DualNumber(x / r, y / r)

  override def /(c: DualNumber): DualNumber = {
    DualNumber(c.x / x, (y * c.x / x - c.y) / x)
  }

  override def conjugate: DualNumber = DualNumber(x, -y)

  override def sqr: DualNumber = {
    val h = x * y
    DualNumber(x * x, h + h)
  }

  override def cube: DualNumber = {
    val x2 = x * x
    DualNumber(x * x2, 3.0 * x2 * y)
  }

  override def exp: DualNumber = {
    val er = Math.exp(x)
    DualNumber(er, er * y)
  }

  @inline override def pow(n: Int): DualNumber = super.pow(n)

  @inline override def **(n: Int): DualNumber = pow(n)

  override def sin: DualNumber =
    DualNumber(Math.sin(x), Math.cos(x) * y)

  override def cos: DualNumber =
    DualNumber(Math.cos(x), -Math.sin(x) * y)

  override def sinh: DualNumber =
    DualNumber(Math.sinh(x), Math.cosh(x) * y)

  override def cosh: DualNumber =
    DualNumber(Math.cosh(x), Math.sinh(x) * y)

  override def tan: DualNumber = {
    val cx = Math.cos(x)
    DualNumber(Math.tan(x), y / (cx * cx))
  }

  override def tanh: DualNumber = {
    val cx = Math.cosh(x)
    DualNumber(Math.tanh(x), y / (cx * cx))
  }


  def epsilonTimes: DualNumber =
    DualNumber(0.0, x)

  def timesEpsilon: DualNumber =
    DualNumber(0.0, x)


  override def toRealVector: RealVector2 =
    RealVector2(Real(x), Real(y))


  def toString(nf: NumberFormat,
               parentheses: Boolean = false,
               negativeParentheses: Boolean = false,
               sign: Boolean = false): String = {
    val cnf = new ComplexNumberFormatter(nf, parentheses, negativeParentheses, sign)
    cnf.addNumberString(x)
    cnf.addNumberString(y, "ε")
    cnf.toString
  }

  override def toString: String = toString(NumberFormatHelper.getDefaultNumberFormat)

}

object DualNumber {

  val zero: DualNumber = DualNumber(0.0)
  val one: DualNumber = DualNumber(1.0)
  val epsilon: DualNumber = DualNumber(0.0, 1.0)
  val minusOne: DualNumber = DualNumber(-1.0)
  val minusEpsilon: DualNumber = DualNumber(0.0, -1.0)


  implicit def doubleToDualNumber(x: Double): DualNumber =
    DualNumber(x)

  implicit def realToDualNumber(x: Real): DualNumber =
    DualNumber(x.x)

  implicit def coordinateToDualNumber(c: Coordinate): DualNumber =
    DualNumber(c.getX, c.getY)

  implicit val optDualNumberSummonable: OptHigherNumberSummonable[OptDualNumber, DualNumber] =
    new OptHigherNumberSummonable[OptDualNumber, DualNumber] with Serializable {
      override val none: OptDualNumber = OptDualNumber.none
      override val zero: DualNumber = DualNumber.zero
      override val unit: DualNumber = DualNumber.one
    }

}

case object NoDualNumber
  extends OptDualNumber
    with NoHigherNumber[OptDualNumber, DualNumber] {

  override def toRealVector: RealVector2 =
    RealVector2(OptReal.none, OptReal.none)

  override def toString: String = "na"

}
