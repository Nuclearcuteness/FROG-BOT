package p359p0;

import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;
import p195W6.AbstractC5444k;
import p304j$.util.function.DoubleUnaryOperator$CC;
import p368q0.AbstractC10659c;
import p368q0.C10660d;
import p368q0.C10672p;
import p368q0.C10673q;
import p368q0.C10674r;
import p368q0.C10675s;
import p368q0.InterfaceC10665i;

/* renamed from: p0.G */
/* loaded from: classes.dex */
public abstract class AbstractC10499G {
    /* renamed from: a */
    public static final ColorSpace m16866a(AbstractC10659c abstractC10659c) {
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45419c)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45431o)) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45432p)) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45429m)) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45424h)) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45423g)) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45434r)) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45433q)) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45425i)) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45426j)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45421e)) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45422f)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45420d)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45427k)) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45430n)) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (AbstractC5444k.m9023c(abstractC10659c, C10660d.f45428l)) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(abstractC10659c instanceof C10673q)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        C10673q c10673q = (C10673q) abstractC10659c;
        float[] m17168a = c10673q.f45465d.m17168a();
        C10674r c10674r = c10673q.f45468g;
        ColorSpace.Rgb.TransferParameters transferParameters = c10674r != null ? new ColorSpace.Rgb.TransferParameters(c10674r.f45480b, c10674r.f45481c, c10674r.f45482d, c10674r.f45483e, c10674r.f45484f, c10674r.f45485g, c10674r.f45479a) : null;
        if (transferParameters != null) {
            return new ColorSpace.Rgb(abstractC10659c.f45414a, c10673q.f45469h, m17168a, transferParameters);
        }
        String str = abstractC10659c.f45414a;
        final C10672p c10672p = c10673q.f45473l;
        final int i8 = 0;
        DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: p0.E
            public final /* synthetic */ DoubleUnaryOperator andThen(DoubleUnaryOperator doubleUnaryOperator2) {
                int i9 = i8;
                return DoubleUnaryOperator$CC.$default$andThen(this, doubleUnaryOperator2);
            }

            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d8) {
                switch (i8) {
                    case 0:
                        return ((Number) ((C10672p) c10672p).mo350c(Double.valueOf(d8))).doubleValue();
                    default:
                        return ((Number) ((C10672p) c10672p).mo350c(Double.valueOf(d8))).doubleValue();
                }
            }

            public final /* synthetic */ DoubleUnaryOperator compose(DoubleUnaryOperator doubleUnaryOperator2) {
                int i9 = i8;
                return DoubleUnaryOperator$CC.$default$compose(this, doubleUnaryOperator2);
            }
        };
        final C10672p c10672p2 = c10673q.f45476o;
        final int i9 = 1;
        C10673q c10673q2 = (C10673q) abstractC10659c;
        return new ColorSpace.Rgb(str, c10673q.f45469h, m17168a, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: p0.E
            public final /* synthetic */ DoubleUnaryOperator andThen(DoubleUnaryOperator doubleUnaryOperator2) {
                int i92 = i9;
                return DoubleUnaryOperator$CC.$default$andThen(this, doubleUnaryOperator2);
            }

            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d8) {
                switch (i9) {
                    case 0:
                        return ((Number) ((C10672p) c10672p2).mo350c(Double.valueOf(d8))).doubleValue();
                    default:
                        return ((Number) ((C10672p) c10672p2).mo350c(Double.valueOf(d8))).doubleValue();
                }
            }

            public final /* synthetic */ DoubleUnaryOperator compose(DoubleUnaryOperator doubleUnaryOperator2) {
                int i92 = i9;
                return DoubleUnaryOperator$CC.$default$compose(this, doubleUnaryOperator2);
            }
        }, c10673q2.f45466e, c10673q2.f45467f);
    }

    /* renamed from: b */
    public static final AbstractC10659c m16867b(final ColorSpace colorSpace) {
        int id;
        int ordinal;
        int ordinal2;
        int ordinal3;
        int ordinal4;
        int ordinal5;
        int ordinal6;
        int ordinal7;
        int ordinal8;
        int ordinal9;
        int ordinal10;
        int ordinal11;
        int ordinal12;
        int ordinal13;
        int ordinal14;
        int ordinal15;
        int ordinal16;
        ColorSpace.Rgb.TransferParameters transferParameters;
        float[] whitePoint;
        C10675s c10675s;
        float[] whitePoint2;
        float[] whitePoint3;
        C10674r c10674r;
        String name;
        float[] primaries;
        float[] transform;
        float minValue;
        float maxValue;
        int id2;
        double d8;
        double d9;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        float[] whitePoint4;
        float[] whitePoint5;
        float[] whitePoint6;
        ColorSpace.Named unused;
        ColorSpace.Named unused2;
        ColorSpace.Named unused3;
        ColorSpace.Named unused4;
        ColorSpace.Named unused5;
        ColorSpace.Named unused6;
        ColorSpace.Named unused7;
        ColorSpace.Named unused8;
        ColorSpace.Named unused9;
        ColorSpace.Named unused10;
        ColorSpace.Named unused11;
        ColorSpace.Named unused12;
        ColorSpace.Named unused13;
        ColorSpace.Named unused14;
        ColorSpace.Named unused15;
        ColorSpace.Named unused16;
        id = colorSpace.getId();
        unused = ColorSpace.Named.SRGB;
        ordinal = ColorSpace.Named.SRGB.ordinal();
        if (id == ordinal) {
            return C10660d.f45419c;
        }
        unused2 = ColorSpace.Named.ACES;
        ordinal2 = ColorSpace.Named.ACES.ordinal();
        if (id == ordinal2) {
            return C10660d.f45431o;
        }
        unused3 = ColorSpace.Named.ACESCG;
        ordinal3 = ColorSpace.Named.ACESCG.ordinal();
        if (id == ordinal3) {
            return C10660d.f45432p;
        }
        unused4 = ColorSpace.Named.ADOBE_RGB;
        ordinal4 = ColorSpace.Named.ADOBE_RGB.ordinal();
        if (id == ordinal4) {
            return C10660d.f45429m;
        }
        unused5 = ColorSpace.Named.BT2020;
        ordinal5 = ColorSpace.Named.BT2020.ordinal();
        if (id == ordinal5) {
            return C10660d.f45424h;
        }
        unused6 = ColorSpace.Named.BT709;
        ordinal6 = ColorSpace.Named.BT709.ordinal();
        if (id == ordinal6) {
            return C10660d.f45423g;
        }
        unused7 = ColorSpace.Named.CIE_LAB;
        ordinal7 = ColorSpace.Named.CIE_LAB.ordinal();
        if (id == ordinal7) {
            return C10660d.f45434r;
        }
        unused8 = ColorSpace.Named.CIE_XYZ;
        ordinal8 = ColorSpace.Named.CIE_XYZ.ordinal();
        if (id == ordinal8) {
            return C10660d.f45433q;
        }
        unused9 = ColorSpace.Named.DCI_P3;
        ordinal9 = ColorSpace.Named.DCI_P3.ordinal();
        if (id == ordinal9) {
            return C10660d.f45425i;
        }
        unused10 = ColorSpace.Named.DISPLAY_P3;
        ordinal10 = ColorSpace.Named.DISPLAY_P3.ordinal();
        if (id == ordinal10) {
            return C10660d.f45426j;
        }
        unused11 = ColorSpace.Named.EXTENDED_SRGB;
        ordinal11 = ColorSpace.Named.EXTENDED_SRGB.ordinal();
        if (id == ordinal11) {
            return C10660d.f45421e;
        }
        unused12 = ColorSpace.Named.LINEAR_EXTENDED_SRGB;
        ordinal12 = ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal();
        if (id == ordinal12) {
            return C10660d.f45422f;
        }
        unused13 = ColorSpace.Named.LINEAR_SRGB;
        ordinal13 = ColorSpace.Named.LINEAR_SRGB.ordinal();
        if (id == ordinal13) {
            return C10660d.f45420d;
        }
        unused14 = ColorSpace.Named.NTSC_1953;
        ordinal14 = ColorSpace.Named.NTSC_1953.ordinal();
        if (id == ordinal14) {
            return C10660d.f45427k;
        }
        unused15 = ColorSpace.Named.PRO_PHOTO_RGB;
        ordinal15 = ColorSpace.Named.PRO_PHOTO_RGB.ordinal();
        if (id == ordinal15) {
            return C10660d.f45430n;
        }
        unused16 = ColorSpace.Named.SMPTE_C;
        ordinal16 = ColorSpace.Named.SMPTE_C.ordinal();
        if (id == ordinal16) {
            return C10660d.f45428l;
        }
        if (!AbstractC10493A.m16816h(colorSpace)) {
            return C10660d.f45419c;
        }
        transferParameters = AbstractC10493A.m16814f(colorSpace).getTransferParameters();
        whitePoint = AbstractC10493A.m16814f(colorSpace).getWhitePoint();
        if (whitePoint.length == 3) {
            whitePoint4 = AbstractC10493A.m16814f(colorSpace).getWhitePoint();
            float f8 = whitePoint4[0];
            whitePoint5 = AbstractC10493A.m16814f(colorSpace).getWhitePoint();
            float f9 = whitePoint5[1];
            whitePoint6 = AbstractC10493A.m16814f(colorSpace).getWhitePoint();
            float f10 = f8 + f9 + whitePoint6[2];
            c10675s = new C10675s(f8 / f10, f9 / f10);
        } else {
            whitePoint2 = AbstractC10493A.m16814f(colorSpace).getWhitePoint();
            float f11 = whitePoint2[0];
            whitePoint3 = AbstractC10493A.m16814f(colorSpace).getWhitePoint();
            c10675s = new C10675s(f11, whitePoint3[1]);
        }
        C10675s c10675s2 = c10675s;
        if (transferParameters != null) {
            d8 = transferParameters.g;
            d9 = transferParameters.a;
            d10 = transferParameters.b;
            d11 = transferParameters.c;
            d12 = transferParameters.d;
            d13 = transferParameters.e;
            d14 = transferParameters.f;
            c10674r = new C10674r(d8, d9, d10, d11, d12, d13, d14);
        } else {
            c10674r = null;
        }
        C10674r c10674r2 = c10674r;
        name = AbstractC10493A.m16814f(colorSpace).getName();
        primaries = AbstractC10493A.m16814f(colorSpace).getPrimaries();
        transform = AbstractC10493A.m16814f(colorSpace).getTransform();
        final int i8 = 0;
        InterfaceC10665i interfaceC10665i = new InterfaceC10665i() { // from class: p0.F
            @Override // p368q0.InterfaceC10665i
            /* renamed from: c */
            public final double mo928c(double d15) {
                DoubleUnaryOperator oetf;
                DoubleUnaryOperator eotf;
                switch (i8) {
                    case 0:
                        oetf = AbstractC10493A.m16814f(colorSpace).getOetf();
                        return oetf.applyAsDouble(d15);
                    default:
                        eotf = AbstractC10493A.m16814f(colorSpace).getEotf();
                        return eotf.applyAsDouble(d15);
                }
            }
        };
        final int i9 = 1;
        InterfaceC10665i interfaceC10665i2 = new InterfaceC10665i() { // from class: p0.F
            @Override // p368q0.InterfaceC10665i
            /* renamed from: c */
            public final double mo928c(double d15) {
                DoubleUnaryOperator oetf;
                DoubleUnaryOperator eotf;
                switch (i9) {
                    case 0:
                        oetf = AbstractC10493A.m16814f(colorSpace).getOetf();
                        return oetf.applyAsDouble(d15);
                    default:
                        eotf = AbstractC10493A.m16814f(colorSpace).getEotf();
                        return eotf.applyAsDouble(d15);
                }
            }
        };
        minValue = colorSpace.getMinValue(0);
        maxValue = colorSpace.getMaxValue(0);
        id2 = AbstractC10493A.m16814f(colorSpace).getId();
        return new C10673q(name, primaries, c10675s2, transform, interfaceC10665i, interfaceC10665i2, minValue, maxValue, c10674r2, id2);
    }
}
