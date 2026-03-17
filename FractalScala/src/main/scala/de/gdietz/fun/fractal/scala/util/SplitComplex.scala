package de.gdietz.fun.fractal.scala.util

import de.gdietz.fun.fractal.util.ComplexNumberFormatter
import de.gdietz.fun.fractal.util.Coordinate
import de.gdietz.util.NumberFormatHelper

import java.text.NumberFormat
import scala.language.implicitConversions

sealed trait OptSplitComplex
  extends SummonableOptHigherNumber[OptSplitComplex, SplitComplex]
    with Product with Serializable {

  override def none: OptSplitComplex = NoSplitComplex
  override def zero: SplitComplex = SplitComplex.zero
  override def unit: SplitComplex = SplitComplex.one

  def toRealVector: RealVector2

}

object OptSplitComplex {

  def apply(x: Double, y: Double = 0.0): OptSplitComplex =
    SplitComplex(x, y)

  val none: OptSplitComplex = NoSplitComplex


  implicit def doubleToOptSplitComplex(x: Double): OptSplitComplex =
    SplitComplex(x)

  implicit def optRealToOptSplitComplex(x: OptReal): OptSplitComplex =
    x match {
      case Real(x) => SplitComplex(x)
      case _ => NoSplitComplex
    }

  implicit def coordinateToOptSplitComplex(c: Coordinate): OptSplitComplex =
    SplitComplex(c.getX, c.getY)

}


case class SplitComplex(x: Double, y: Double = 0.0)
  extends OptSplitComplex
    with SomeHigherNumber[OptSplitComplex, SplitComplex]
    with HigherExpNumber[SplitComplex] {

  override def isZero: Boolean = x == 0.0 && y == 0.0

  override def isUnit: Boolean = x == 1.0 && y == 0.0

  def absSqr: Double = x * x - y * y

  @inline def abs: Double = Math.sqrt(absSqr)

  override def normSqr: Double = x * x - y * y

  def arg: Double =
    if (x == 0.0 && y == 0.0) 0.0
    else Math.atan2(y, x)

  override def unary_- : SplitComplex = SplitComplex(-x, -y)

  override def +(r: Double): SplitComplex = SplitComplex(x + r, y)

  override def +(c: SplitComplex): SplitComplex = SplitComplex(x + c.x, y + c.y)

  override def -(r: Double): SplitComplex = SplitComplex(x - r, y)

  override def -:(r: Double): SplitComplex = SplitComplex(r - x, -y)

  override def -(c: SplitComplex): SplitComplex = SplitComplex(x - c.x, y - c.y)

  override def *(r: Double): SplitComplex = SplitComplex(r * x, r * y)

  override def *(c: SplitComplex): SplitComplex = SplitComplex(x * c.x + y * c.y, x * c.y + y * c.x)

  override def inverse: SplitComplex = {
    val den = absSqr
    SplitComplex(x / den, -y / den)
  }

  override def /(r: Double): SplitComplex = SplitComplex(x / r, y / r)

  override def /(c: SplitComplex): SplitComplex = {
    val den = c.absSqr
    SplitComplex((x * c.x - y * c.y) / den, (y * c.x - x * c.y) / den)
  }

  override def conjugate: SplitComplex = SplitComplex(x, -y)

  override def sqr: SplitComplex = {
    val h = x * y
    SplitComplex(x * x + y * y, h + h)
  }

  override def cube: SplitComplex = {
    val x2 = x * x
    val y2 = y * y
    SplitComplex(x * (x2 + 3.0 * y2), (3.0 * x2 + y2) * y)
  }

  override def exp: SplitComplex = {
    val er = Math.exp(x)
    SplitComplex(er * Math.cosh(y), er * Math.sinh(y))
  }

  @inline override def pow(n: Int): SplitComplex = super.pow(n)

  @inline override def **(n: Int): SplitComplex = pow(n)

  override def sin: SplitComplex =
    SplitComplex(Math.sin(x) * Math.cos(y), Math.cos(x) * Math.sin(y))

  override def cos: SplitComplex =
    SplitComplex(Math.cos(x) * Math.cos(y), -Math.sin(x) * Math.sin(y))

  override def sinh: SplitComplex =
    SplitComplex(Math.sinh(x) * Math.cosh(y), Math.cosh(x) * Math.sinh(y))

  override def cosh: SplitComplex =
    SplitComplex(Math.cosh(x) * Math.cosh(y), Math.sinh(x) * Math.sinh(y))

  override def tan: SplitComplex = {
    val dx = x + x
    val dy = y + y
    val h = Math.cos(dx) + Math.cos(dy)
    SplitComplex(Math.sin(dx) / h, Math.sin(dy) / h)
  }

  override def tanh: SplitComplex = {
    val dx = x + x
    val dy = y + y
    val h = Math.cosh(dx) + Math.cosh(dy)
    SplitComplex(Math.sinh(dx) / h, Math.sinh(dy) / h)
  }


  def jTimes: SplitComplex =
    SplitComplex(y, x)

  def timesJ: SplitComplex =
    SplitComplex(y, x)


  override def toRealVector: RealVector2 =
    RealVector2(Real(x), Real(y))


  def toString(nf: NumberFormat,
               parentheses: Boolean = false,
               negativeParentheses: Boolean = false,
               sign: Boolean = false): String = {
    val cnf = new ComplexNumberFormatter(nf, parentheses, negativeParentheses, sign)
    cnf.addNumberString(x)
    cnf.addNumberString(y, "j")
    cnf.toString
  }

  override def toString: String = toString(NumberFormatHelper.getDefaultNumberFormat)

}

object SplitComplex {

  val zero: SplitComplex = SplitComplex(0.0)
  val one: SplitComplex = SplitComplex(1.0)
  val j: SplitComplex = SplitComplex(0.0, 1.0)
  val minusOne: SplitComplex = SplitComplex(-1.0)
  val minusJ: SplitComplex = SplitComplex(0.0, -1.0)


  implicit def doubleToSplitComplex(x: Double): SplitComplex =
    SplitComplex(x)

  implicit def realToSplitComplex(x: Real): SplitComplex =
    SplitComplex(x.x)

  implicit def coordinateToSplitComplex(c: Coordinate): SplitComplex =
    SplitComplex(c.getX, c.getY)

  implicit val optSplitComplexSummonable: OptHigherNumberSummonable[OptSplitComplex, SplitComplex] =
    new OptHigherNumberSummonable[OptSplitComplex, SplitComplex] with Serializable {
      override val none: OptSplitComplex = OptSplitComplex.none
      override val zero: SplitComplex = SplitComplex.zero
      override val unit: SplitComplex = SplitComplex.one
    }

}

case object NoSplitComplex
  extends OptSplitComplex
    with NoHigherNumber[OptSplitComplex, SplitComplex] {

  override def toRealVector: RealVector2 =
    RealVector2(OptReal.none, OptReal.none)

  override def toString: String = "na"

}
