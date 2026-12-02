package p333m0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import com.frogmode.skeleton.R;
import com.google.android.gms.internal.cast.AbstractC6773z;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import p008B.AbstractC0203L;
import p012B3.C0331a;
import p017C.C0410j;
import p036E1.AbstractC0718c;
import p041E6.C0907f;
import p044F0.AbstractC1022e0;
import p044F0.C1029i;
import p044F0.InterfaceC1031j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1146o;
import p059G6.C1327e;
import p059G6.C1331i;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1652w0;
import p070I0.C1608h1;
import p070I0.C1660z;
import p102L6.EnumC2975a;
import p121O0.AbstractC3225m;
import p129P.AbstractC3487a;
import p136P7.AbstractC3594p;
import p136P7.C3565A;
import p162T.C4414r;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p206Y.C5707d;
import p244c1.InterfaceC6447b;
import p259d7.C6903n;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7050q;
import p266e7.AbstractC7056w;
import p276g.C7330a;
import p293h7.AbstractC7635F;
import p293h7.C7707t;
import p295i0.AbstractC7737p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p340m7.C10222t;
import p342n0.AbstractC10245d;
import p342n0.C10243b;
import p342n0.C10263v;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10532h;
import p359p0.C10539o;
import p359p0.C10540p;
import p359p0.C10550z;
import p360p1.AbstractC10552b;
import p377r0.InterfaceC10742d;
import p383r7.C10808d;
import p385s0.C10849c;
import p394t1.C10916L;
import p398t7.C11137a;
import p398t7.C11140d;
import p398t7.C11142f;
import p398t7.C11145i;
import p400u0.AbstractC11205b;
import p400u0.C11204a;
import p406u7.InterfaceC11322b;
import p408v0.AbstractC11419I;
import p408v0.C11416F;
import p408v0.C11417G;
import p408v0.C11420J;
import p408v0.C11421K;
import p408v0.C11425d;
import p408v0.C11428g;
import p408v0.C11430i;
import p414v7.AbstractC11579X;
import p414v7.C11557A;
import p414v7.C11561E;
import p414v7.C11563G;
import p414v7.C11570N;
import p414v7.C11576U;
import p414v7.C11578W;
import p414v7.C11588d;
import p415w.C11655Z;
import p415w.C11700w;
import p420w4.C11826u;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11846c;
import p423w7.C11863t;
import p423w7.C11869z;
import p426x1.C11886a;
import p442z0.C12293a;
import p445z3.AbstractC12403y;
import p445z3.C12365F;
import p445z3.C12366G;
import p445z3.C12367H;
import p445z3.C12385g;

/* renamed from: m0.l */
/* loaded from: classes.dex */
public abstract class AbstractC10108l implements Encoder, InterfaceC11322b {
    /* renamed from: G */
    public static C11204a m16104G(C10532h c10532h, int i8) {
        Bitmap bitmap = c10532h.f44691a;
        C11204a c11204a = new C11204a(c10532h, AbstractC3487a.m6332g(bitmap.getWidth(), bitmap.getHeight()));
        c11204a.f47644s = i8;
        return c11204a;
    }

    /* renamed from: H */
    public static final C11700w m16105H(float f8, long j8) {
        return new C11700w(f8, new C10525d0(j8));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0064  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m16106I(AbstractC11205b abstractC11205b, String str, InterfaceC7738q interfaceC7738q, InterfaceC7725d interfaceC7725d, InterfaceC1031j interfaceC1031j, float f8, C10550z c10550z, C5155q c5155q, int i8, int i9) {
        int i10;
        InterfaceC7725d interfaceC7725d2;
        int i11;
        InterfaceC1031j interfaceC1031j2;
        int i12;
        float f9;
        int i13;
        C10550z c10550z2;
        int i14;
        InterfaceC7725d interfaceC7725d3;
        InterfaceC1031j interfaceC1031j3;
        float f10;
        C5154p0 m8541v;
        c5155q.m8509a0(1142754848);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8524i(abstractC11205b) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(str) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        int i15 = i9 & 8;
        if (i15 != 0) {
            i10 |= 3072;
        } else if ((i8 & 3072) == 0) {
            interfaceC7725d2 = interfaceC7725d;
            i10 |= c5155q.m8520g(interfaceC7725d2) ? 2048 : 1024;
            i11 = i9 & 16;
            if (i11 == 0) {
                i10 |= 24576;
            } else if ((i8 & 24576) == 0) {
                interfaceC1031j2 = interfaceC1031j;
                i10 |= c5155q.m8520g(interfaceC1031j2) ? 16384 : 8192;
                i12 = i9 & 32;
                if (i12 != 0) {
                    i10 |= 196608;
                } else if ((196608 & i8) == 0) {
                    f9 = f8;
                    i10 |= c5155q.m8514d(f9) ? 131072 : 65536;
                    i13 = i9 & 64;
                    if (i13 == 0) {
                        i10 |= 1572864;
                    } else if ((1572864 & i8) == 0) {
                        c10550z2 = c10550z;
                        i10 |= c5155q.m8520g(c10550z2) ? 1048576 : 524288;
                        if ((599187 & i10) == 599186 || !c5155q.m8487E()) {
                            InterfaceC7738q interfaceC7738q2 = C7735n.f31624m;
                            if (i15 != 0) {
                                interfaceC7725d2 = C7723b.f31603q;
                            }
                            if (i11 != 0) {
                                interfaceC1031j2 = C1029i.f3680b;
                            }
                            if (i12 != 0) {
                                f9 = 1.0f;
                            }
                            if (i13 != 0) {
                                c10550z2 = null;
                            }
                            if (str != null) {
                                c5155q.m8506Y(1040258775);
                                boolean z8 = (i10 & 112) == 32;
                                Object m8497O = c5155q.m8497O();
                                if (z8 || m8497O == C5145l.f20694a) {
                                    m8497O = new C0410j(str, 2);
                                    c5155q.m8525i0(m8497O);
                                }
                                interfaceC7738q2 = AbstractC3225m.m5612a(interfaceC7738q2, false, (InterfaceC5042c) m8497O);
                                c5155q.m8536q(false);
                            } else {
                                c5155q.m8506Y(1040398089);
                                c5155q.m8536q(false);
                            }
                            InterfaceC7725d interfaceC7725d4 = interfaceC7725d2;
                            float f11 = f9;
                            InterfaceC1031j interfaceC1031j4 = interfaceC1031j2;
                            InterfaceC7738q m10255d = AbstractC6092a.m10255d(AbstractC10102f.m16048O(interfaceC7738q.mo483j(interfaceC7738q2)), abstractC11205b, interfaceC7725d4, interfaceC1031j4, f11, c10550z2, 2);
                            C11655Z c11655z = C11655Z.f49373a;
                            i14 = c5155q.f20740P;
                            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10255d);
                            InterfaceC5142j0 m8533n = c5155q.m8533n();
                            InterfaceC1392l.f4899d.getClass();
                            C1388j c1388j = C1390k.f4891b;
                            c5155q.m8513c0();
                            if (c5155q.f20739O) {
                                c5155q.m8532m(c1388j);
                            } else {
                                c5155q.m8531l0();
                            }
                            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c11655z);
                            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                            C1386i c1386i = C1390k.f4896g;
                            if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                                AbstractC10303E.m16437A(i14, c5155q, i14, c1386i);
                            }
                            c5155q.m8536q(true);
                            interfaceC7725d3 = interfaceC7725d4;
                            interfaceC1031j3 = interfaceC1031j4;
                            f10 = f11;
                        } else {
                            c5155q.m8500S();
                            interfaceC7725d3 = interfaceC7725d2;
                            interfaceC1031j3 = interfaceC1031j2;
                            f10 = f9;
                        }
                        C10550z c10550z3 = c10550z2;
                        m8541v = c5155q.m8541v();
                        if (m8541v != null) {
                            m8541v.f20721d = new C4414r(abstractC11205b, str, interfaceC7738q, interfaceC7725d3, interfaceC1031j3, f10, c10550z3, i8, i9);
                            return;
                        }
                        return;
                    }
                    c10550z2 = c10550z;
                    if ((599187 & i10) == 599186) {
                    }
                    InterfaceC7738q interfaceC7738q22 = C7735n.f31624m;
                    if (i15 != 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (i12 != 0) {
                    }
                    if (i13 != 0) {
                    }
                    if (str != null) {
                    }
                    InterfaceC7725d interfaceC7725d42 = interfaceC7725d2;
                    float f112 = f9;
                    InterfaceC1031j interfaceC1031j42 = interfaceC1031j2;
                    InterfaceC7738q m10255d2 = AbstractC6092a.m10255d(AbstractC10102f.m16048O(interfaceC7738q.mo483j(interfaceC7738q22)), abstractC11205b, interfaceC7725d42, interfaceC1031j42, f112, c10550z2, 2);
                    C11655Z c11655z2 = C11655Z.f49373a;
                    i14 = c5155q.f20740P;
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10255d2);
                    InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c11655z2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (!c5155q.f20739O) {
                    }
                    AbstractC10303E.m16437A(i14, c5155q, i14, c1386i2);
                    c5155q.m8536q(true);
                    interfaceC7725d3 = interfaceC7725d42;
                    interfaceC1031j3 = interfaceC1031j42;
                    f10 = f112;
                    C10550z c10550z32 = c10550z2;
                    m8541v = c5155q.m8541v();
                    if (m8541v != null) {
                    }
                }
                f9 = f8;
                i13 = i9 & 64;
                if (i13 == 0) {
                }
                c10550z2 = c10550z;
                if ((599187 & i10) == 599186) {
                }
                InterfaceC7738q interfaceC7738q222 = C7735n.f31624m;
                if (i15 != 0) {
                }
                if (i11 != 0) {
                }
                if (i12 != 0) {
                }
                if (i13 != 0) {
                }
                if (str != null) {
                }
                InterfaceC7725d interfaceC7725d422 = interfaceC7725d2;
                float f1122 = f9;
                InterfaceC1031j interfaceC1031j422 = interfaceC1031j2;
                InterfaceC7738q m10255d22 = AbstractC6092a.m10255d(AbstractC10102f.m16048O(interfaceC7738q.mo483j(interfaceC7738q222)), abstractC11205b, interfaceC7725d422, interfaceC1031j422, f1122, c10550z2, 2);
                C11655Z c11655z22 = C11655Z.f49373a;
                i14 = c5155q.f20740P;
                InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q, m10255d22);
                InterfaceC5142j0 m8533n22 = c5155q.m8533n();
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j22 = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c11655z22);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n22);
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c22);
                C1386i c1386i22 = C1390k.f4896g;
                if (!c5155q.f20739O) {
                }
                AbstractC10303E.m16437A(i14, c5155q, i14, c1386i22);
                c5155q.m8536q(true);
                interfaceC7725d3 = interfaceC7725d422;
                interfaceC1031j3 = interfaceC1031j422;
                f10 = f1122;
                C10550z c10550z322 = c10550z2;
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                }
            }
            interfaceC1031j2 = interfaceC1031j;
            i12 = i9 & 32;
            if (i12 != 0) {
            }
            f9 = f8;
            i13 = i9 & 64;
            if (i13 == 0) {
            }
            c10550z2 = c10550z;
            if ((599187 & i10) == 599186) {
            }
            InterfaceC7738q interfaceC7738q2222 = C7735n.f31624m;
            if (i15 != 0) {
            }
            if (i11 != 0) {
            }
            if (i12 != 0) {
            }
            if (i13 != 0) {
            }
            if (str != null) {
            }
            InterfaceC7725d interfaceC7725d4222 = interfaceC7725d2;
            float f11222 = f9;
            InterfaceC1031j interfaceC1031j4222 = interfaceC1031j2;
            InterfaceC7738q m10255d222 = AbstractC6092a.m10255d(AbstractC10102f.m16048O(interfaceC7738q.mo483j(interfaceC7738q2222)), abstractC11205b, interfaceC7725d4222, interfaceC1031j4222, f11222, c10550z2, 2);
            C11655Z c11655z222 = C11655Z.f49373a;
            i14 = c5155q.f20740P;
            InterfaceC7738q m13360c222 = AbstractC7739r.m13360c(c5155q, m10255d222);
            InterfaceC5142j0 m8533n222 = c5155q.m8533n();
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j222 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c11655z222);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n222);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c222);
            C1386i c1386i222 = C1390k.f4896g;
            if (!c5155q.f20739O) {
            }
            AbstractC10303E.m16437A(i14, c5155q, i14, c1386i222);
            c5155q.m8536q(true);
            interfaceC7725d3 = interfaceC7725d4222;
            interfaceC1031j3 = interfaceC1031j4222;
            f10 = f11222;
            C10550z c10550z3222 = c10550z2;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        interfaceC7725d2 = interfaceC7725d;
        i11 = i9 & 16;
        if (i11 == 0) {
        }
        interfaceC1031j2 = interfaceC1031j;
        i12 = i9 & 32;
        if (i12 != 0) {
        }
        f9 = f8;
        i13 = i9 & 64;
        if (i13 == 0) {
        }
        c10550z2 = c10550z;
        if ((599187 & i10) == 599186) {
        }
        InterfaceC7738q interfaceC7738q22222 = C7735n.f31624m;
        if (i15 != 0) {
        }
        if (i11 != 0) {
        }
        if (i12 != 0) {
        }
        if (i13 != 0) {
        }
        if (str != null) {
        }
        InterfaceC7725d interfaceC7725d42222 = interfaceC7725d2;
        float f112222 = f9;
        InterfaceC1031j interfaceC1031j42222 = interfaceC1031j2;
        InterfaceC7738q m10255d2222 = AbstractC6092a.m10255d(AbstractC10102f.m16048O(interfaceC7738q.mo483j(interfaceC7738q22222)), abstractC11205b, interfaceC7725d42222, interfaceC1031j42222, f112222, c10550z2, 2);
        C11655Z c11655z2222 = C11655Z.f49373a;
        i14 = c5155q.f20740P;
        InterfaceC7738q m13360c2222 = AbstractC7739r.m13360c(c5155q, m10255d2222);
        InterfaceC5142j0 m8533n2222 = c5155q.m8533n();
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2222 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c11655z2222);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2222);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2222);
        C1386i c1386i2222 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i14, c5155q, i14, c1386i2222);
        c5155q.m8536q(true);
        interfaceC7725d3 = interfaceC7725d42222;
        interfaceC1031j3 = interfaceC1031j42222;
        f10 = f112222;
        C10550z c10550z32222 = c10550z2;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: J */
    public static final long m16107J(int i8) {
        long j8 = (i8 << 32) | (0 & 4294967295L);
        int i9 = C12293a.f51928J;
        return j8;
    }

    /* renamed from: K */
    public static final C11588d m16108K(KSerializer kSerializer) {
        AbstractC5444k.m9028h(kSerializer, "elementSerializer");
        return new C11588d(kSerializer, 0);
    }

    /* renamed from: L */
    public static final C11563G m16109L(KSerializer kSerializer, KSerializer kSerializer2) {
        AbstractC5444k.m9028h(kSerializer2, "valueSerializer");
        return new C11563G(kSerializer, kSerializer2);
    }

    /* renamed from: M */
    public static final C11578W m16110M(String str) {
        C11140d c11140d = C11140d.f47430n;
        if (AbstractC7049p.m12354c1(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        Object it = ((C1331i) AbstractC11579X.f49211a.values()).iterator();
        while (((AbstractC0718c) it).hasNext()) {
            KSerializer kSerializer = (KSerializer) ((C1327e) it).next();
            if (str.equals(kSerializer.getDescriptor().mo15775b())) {
                StringBuilder m8452w = AbstractC5147m.m8452w("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                m8452w.append(AbstractC5458y.m9035a(kSerializer.getClass()).m9017c());
                m8452w.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                throw new IllegalArgumentException(AbstractC7050q.m12378t0(m8452w.toString()));
            }
        }
        return new C11578W(str, c11140d);
    }

    /* renamed from: N */
    public static final C10334d m16111N(long j8, long j9) {
        return new C10334d(C10333c.m16533f(j8), C10333c.m16534g(j8), C10336f.m16555e(j9) + C10333c.m16533f(j8), C10336f.m16552b(j9) + C10333c.m16534g(j8));
    }

    /* renamed from: O */
    public static final C11142f m16112O(String str, AbstractC8970b abstractC8970b, SerialDescriptor[] serialDescriptorArr, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(str, "serialName");
        if (AbstractC7049p.m12354c1(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (abstractC8970b.equals(C11145i.f47445f)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        C11137a c11137a = new C11137a(str);
        interfaceC5042c.mo350c(c11137a);
        return new C11142f(str, abstractC8970b, c11137a.f47416c.size(), AbstractC1145n.m2288v0(serialDescriptorArr), c11137a);
    }

    /* renamed from: P */
    public static C11142f m16113P(String str, AbstractC8970b abstractC8970b, SerialDescriptor[] serialDescriptorArr) {
        AbstractC5444k.m9028h(str, "serialName");
        if (AbstractC7049p.m12354c1(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (abstractC8970b.equals(C11145i.f47445f)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        C11137a c11137a = new C11137a(str);
        return new C11142f(str, abstractC8970b, c11137a.f47416c.size(), AbstractC1145n.m2288v0(serialDescriptorArr), c11137a);
    }

    /* renamed from: Q */
    public static final C10334d m16114Q(View view) {
        int[] iArr = AbstractC10245d.f43689a;
        view.getLocationInWindow(iArr);
        float f8 = iArr[0];
        return new C10334d(f8, iArr[1], view.getWidth() + f8, iArr[1] + view.getHeight());
    }

    /* renamed from: R */
    public static final void m16115R(View view) {
        AbstractC5444k.m9028h(view, "<this>");
        Iterator it = new C1146o(new C10916L(view, null)).iterator();
        while (true) {
            C6903n c6903n = (C6903n) it;
            if (!c6903n.hasNext()) {
                return;
            }
            ArrayList arrayList = m16128g0((View) c6903n.next()).f50226a;
            for (int m2344g0 = AbstractC1148q.m2344g0(arrayList); -1 < m2344g0; m2344g0--) {
                ((C1608h1) arrayList.get(m2344g0)).f5649a.m3502e();
            }
        }
    }

    /* renamed from: S */
    public static void m16116S(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: T */
    public static boolean m16117T(File file, Resources resources, int i8) {
        InputStream inputStream;
        try {
            inputStream = resources.openRawResource(i8);
            try {
                boolean m16118U = m16118U(file, inputStream);
                m16116S(inputStream);
                return m16118U;
            } catch (Throwable th) {
                th = th;
                m16116S(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    /* renamed from: U */
    public static boolean m16118U(File file, InputStream inputStream) {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    m16116S(fileOutputStream);
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    return true;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (IOException e8) {
            e = e8;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            m16116S(fileOutputStream2);
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            m16116S(fileOutputStream2);
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            throw th;
        }
    }

    /* renamed from: V */
    public static final void m16119V(C11425d c11425d, C11417G c11417g) {
        int size = c11417g.f48459v.size();
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC11419I abstractC11419I = (AbstractC11419I) c11417g.f48459v.get(i8);
            if (abstractC11419I instanceof C11421K) {
                C11430i c11430i = new C11430i();
                C11421K c11421k = (C11421K) abstractC11419I;
                c11430i.f48547d = c11421k.f48469n;
                c11430i.f48557n = true;
                c11430i.m18644c();
                c11430i.f48562s.m17049g(c11421k.f48470o);
                c11430i.m18644c();
                c11430i.m18644c();
                c11430i.f48545b = c11421k.f48471p;
                c11430i.m18644c();
                c11430i.f48546c = c11421k.f48472q;
                c11430i.m18644c();
                c11430i.f48550g = c11421k.f48473r;
                c11430i.m18644c();
                c11430i.f48548e = c11421k.f48474s;
                c11430i.m18644c();
                c11430i.f48549f = c11421k.f48475t;
                c11430i.f48558o = true;
                c11430i.m18644c();
                c11430i.f48551h = c11421k.f48476u;
                c11430i.f48558o = true;
                c11430i.m18644c();
                c11430i.f48552i = c11421k.f48477v;
                c11430i.f48558o = true;
                c11430i.m18644c();
                c11430i.f48553j = c11421k.f48478w;
                c11430i.f48558o = true;
                c11430i.m18644c();
                c11430i.f48554k = c11421k.f48479x;
                c11430i.f48559p = true;
                c11430i.m18644c();
                c11430i.f48555l = c11421k.f48480y;
                c11430i.f48559p = true;
                c11430i.m18644c();
                c11430i.f48556m = c11421k.f48481z;
                c11430i.f48559p = true;
                c11430i.m18644c();
                c11425d.m18647e(i8, c11430i);
            } else if (abstractC11419I instanceof C11417G) {
                C11425d c11425d2 = new C11425d();
                C11417G c11417g2 = (C11417G) abstractC11419I;
                c11425d2.f48500k = c11417g2.f48450m;
                c11425d2.m18644c();
                c11425d2.f48501l = c11417g2.f48451n;
                c11425d2.f48508s = true;
                c11425d2.m18644c();
                c11425d2.f48504o = c11417g2.f48454q;
                c11425d2.f48508s = true;
                c11425d2.m18644c();
                c11425d2.f48505p = c11417g2.f48455r;
                c11425d2.f48508s = true;
                c11425d2.m18644c();
                c11425d2.f48506q = c11417g2.f48456s;
                c11425d2.f48508s = true;
                c11425d2.m18644c();
                c11425d2.f48507r = c11417g2.f48457t;
                c11425d2.f48508s = true;
                c11425d2.m18644c();
                c11425d2.f48502m = c11417g2.f48452o;
                c11425d2.f48508s = true;
                c11425d2.m18644c();
                c11425d2.f48503n = c11417g2.f48453p;
                c11425d2.f48508s = true;
                c11425d2.m18644c();
                c11425d2.f48495f = c11417g2.f48458u;
                c11425d2.f48496g = true;
                c11425d2.m18644c();
                m16119V(c11425d2, c11417g2);
                c11425d.m18647e(i8, c11425d2);
            }
        }
    }

    /* renamed from: W */
    public static final void m16120W(AbstractC3594p abstractC3594p, C3565A c3565a) {
        try {
            IOException iOException = null;
            for (C3565A c3565a2 : abstractC3594p.mo6617d(c3565a)) {
                try {
                    if (abstractC3594p.m6682e(c3565a2).f13000b) {
                        m16120W(abstractC3594p, c3565a2);
                    }
                    abstractC3594p.mo6616a(c3565a2);
                } catch (IOException e3) {
                    if (iOException == null) {
                        iOException = e3;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    /* renamed from: X */
    public static final void m16121X(InterfaceC10742d interfaceC10742d, C10849c c10849c) {
        c10849c.m17473c(interfaceC10742d.mo2890C().m11306w(), (C10849c) interfaceC10742d.mo2890C().f26215o);
    }

    /* renamed from: Y */
    public static final String m16122Y(Map map) {
        AbstractC5444k.m9028h(map, "map");
        return AbstractC1147p.m2306R0(AbstractC1147p.m2324j1(map.entrySet(), new C0331a(12)), ",", "{\"titles\":{", "}}", 0, null, new C11826u(8), 24);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0036, code lost:
    
        continue;
     */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C10263v m16123b0(C10263v c10263v) {
        int ordinal = c10263v.m16374z0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                AbstractC7737p abstractC7737p = c10263v.f31625m;
                if (!abstractC7737p.f31637y) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                C5707d c5707d = new C5707d(new AbstractC7737p[16]);
                AbstractC7737p abstractC7737p2 = abstractC7737p.f31630r;
                if (abstractC7737p2 == null) {
                    AbstractC1382g.m3000a(c5707d, abstractC7737p);
                } else {
                    c5707d.m9502b(abstractC7737p2);
                }
                while (c5707d.m9512l()) {
                    AbstractC7737p abstractC7737p3 = (AbstractC7737p) c5707d.m9514n(c5707d.f22632o - 1);
                    if ((abstractC7737p3.f31628p & 1024) == 0) {
                        AbstractC1382g.m3000a(c5707d, abstractC7737p3);
                    } else {
                        while (true) {
                            if (abstractC7737p3 == null) {
                                break;
                            }
                            if ((abstractC7737p3.f31627o & 1024) != 0) {
                                C5707d c5707d2 = null;
                                while (abstractC7737p3 != null) {
                                    if (abstractC7737p3 instanceof C10263v) {
                                        C10263v m16123b0 = m16123b0((C10263v) abstractC7737p3);
                                        if (m16123b0 != null) {
                                            return m16123b0;
                                        }
                                    } else if ((abstractC7737p3.f31627o & 1024) != 0 && (abstractC7737p3 instanceof AbstractC1398o)) {
                                        int i8 = 0;
                                        for (AbstractC7737p abstractC7737p4 = ((AbstractC1398o) abstractC7737p3).f4900A; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                                            if ((abstractC7737p4.f31627o & 1024) != 0) {
                                                i8++;
                                                if (i8 == 1) {
                                                    abstractC7737p3 = abstractC7737p4;
                                                } else {
                                                    if (c5707d2 == null) {
                                                        c5707d2 = new C5707d(new AbstractC7737p[16]);
                                                    }
                                                    if (abstractC7737p3 != null) {
                                                        c5707d2.m9502b(abstractC7737p3);
                                                        abstractC7737p3 = null;
                                                    }
                                                    c5707d2.m9502b(abstractC7737p4);
                                                }
                                            }
                                        }
                                        if (i8 == 1) {
                                        }
                                    }
                                    abstractC7737p3 = AbstractC1382g.m3003d(c5707d2);
                                }
                            } else {
                                abstractC7737p3 = abstractC7737p3.f31630r;
                            }
                        }
                    }
                }
            } else if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new C0907f();
                }
            }
            return null;
        }
        return c10263v;
    }

    /* renamed from: c0 */
    public static final C10334d m16124c0(C10263v c10263v) {
        AbstractC1383g0 abstractC1383g0 = c10263v.f31632t;
        return abstractC1383g0 != null ? AbstractC1022e0.m2128f(abstractC1383g0).mo2082A(abstractC1383g0, false) : C10334d.f44134e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x001f, code lost:
    
        continue;
     */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C10263v m16125d0(C10263v c10263v) {
        int ordinal;
        AbstractC7737p abstractC7737p = c10263v.f31625m;
        boolean z8 = abstractC7737p.f31637y;
        if (z8) {
            if (!z8) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            C5707d c5707d = new C5707d(new AbstractC7737p[16]);
            AbstractC7737p abstractC7737p2 = abstractC7737p.f31630r;
            if (abstractC7737p2 == null) {
                AbstractC1382g.m3000a(c5707d, abstractC7737p);
            } else {
                c5707d.m9502b(abstractC7737p2);
            }
            while (c5707d.m9512l()) {
                AbstractC7737p abstractC7737p3 = (AbstractC7737p) c5707d.m9514n(c5707d.f22632o - 1);
                if ((abstractC7737p3.f31628p & 1024) == 0) {
                    AbstractC1382g.m3000a(c5707d, abstractC7737p3);
                } else {
                    while (true) {
                        if (abstractC7737p3 == null) {
                            break;
                        }
                        if ((abstractC7737p3.f31627o & 1024) != 0) {
                            C5707d c5707d2 = null;
                            while (abstractC7737p3 != null) {
                                if (abstractC7737p3 instanceof C10263v) {
                                    C10263v c10263v2 = (C10263v) abstractC7737p3;
                                    if (c10263v2.f31625m.f31637y && ((ordinal = c10263v2.m16374z0().ordinal()) == 0 || ordinal == 1 || ordinal == 2)) {
                                        return c10263v2;
                                    }
                                } else if ((abstractC7737p3.f31627o & 1024) != 0 && (abstractC7737p3 instanceof AbstractC1398o)) {
                                    int i8 = 0;
                                    for (AbstractC7737p abstractC7737p4 = ((AbstractC1398o) abstractC7737p3).f4900A; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                                        if ((abstractC7737p4.f31627o & 1024) != 0) {
                                            i8++;
                                            if (i8 == 1) {
                                                abstractC7737p3 = abstractC7737p4;
                                            } else {
                                                if (c5707d2 == null) {
                                                    c5707d2 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC7737p3 != null) {
                                                    c5707d2.m9502b(abstractC7737p3);
                                                    abstractC7737p3 = null;
                                                }
                                                c5707d2.m9502b(abstractC7737p4);
                                            }
                                        }
                                    }
                                    if (i8 == 1) {
                                    }
                                }
                                abstractC7737p3 = AbstractC1382g.m3003d(c5707d2);
                            }
                        } else {
                            abstractC7737p3 = abstractC7737p3.f31630r;
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: e0 */
    public static final KSerializer m16126e0(KSerializer kSerializer) {
        AbstractC5444k.m9028h(kSerializer, "<this>");
        return kSerializer.getDescriptor().mo15781i() ? kSerializer : new C11570N(kSerializer);
    }

    /* renamed from: f0 */
    public static Object m16127f0(String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC10552b.m17071a(str, bundle);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (C7330a.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    /* renamed from: g0 */
    public static final C11886a m16128g0(View view) {
        C11886a c11886a = (C11886a) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (c11886a != null) {
            return c11886a;
        }
        C11886a c11886a2 = new C11886a();
        view.setTag(R.id.pooling_container_listener_holder_tag, c11886a2);
        return c11886a2;
    }

    /* renamed from: h0 */
    public static File m16129h0(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i8 = 0; i8 < 100; i8++) {
            File file = new File(cacheDir, str + i8);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    /* renamed from: i0 */
    public static int m16130i0(int i8) {
        if (i8 == 1) {
            return 0;
        }
        if (i8 == 2) {
            return 1;
        }
        if (i8 == 4) {
            return 2;
        }
        if (i8 == 8) {
            return 3;
        }
        if (i8 == 16) {
            return 4;
        }
        if (i8 == 32) {
            return 5;
        }
        if (i8 == 64) {
            return 6;
        }
        if (i8 == 128) {
            return 7;
        }
        if (i8 == 256) {
            return 8;
        }
        throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "type needs to be >= FIRST and <= LAST, type="));
    }

    /* renamed from: j0 */
    public static final boolean m16131j0(C10263v c10263v) {
        C1351G c1351g;
        AbstractC1383g0 abstractC1383g0;
        C1351G c1351g2;
        AbstractC1383g0 abstractC1383g02 = c10263v.f31632t;
        return (abstractC1383g02 == null || (c1351g = abstractC1383g02.f4874x) == null || !c1351g.m2846F() || (abstractC1383g0 = c10263v.f31632t) == null || (c1351g2 = abstractC1383g0.f4874x) == null || !c1351g2.m2845E()) ? false : true;
    }

    /* renamed from: k0 */
    public static final ArrayList m16132k0(Map map, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            C12385g c12385g = (C12385g) entry.getValue();
            Boolean valueOf = c12385g != null ? Boolean.valueOf(c12385g.f52279b) : null;
            AbstractC5444k.m9025e(valueOf);
            if (!valueOf.booleanValue() && !c12385g.f52280c) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set keySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : keySet) {
            if (((Boolean) interfaceC5042c.mo350c((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: l0 */
    public static MappedByteBuffer m16133l0(Context context, Uri uri) {
        ParcelFileDescriptor openFileDescriptor;
        try {
            openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
        } catch (IOException unused) {
        }
        if (openFileDescriptor == null) {
            if (openFileDescriptor != null) {
                openFileDescriptor.close();
                return null;
            }
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                openFileDescriptor.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: m0 */
    public static final C12366G m16134m0(InterfaceC5042c interfaceC5042c) {
        C12367H c12367h = new C12367H();
        interfaceC5042c.mo350c(c12367h);
        boolean z8 = c12367h.f52239b;
        C12365F c12365f = c12367h.f52238a;
        boolean z9 = c12367h.f52240c;
        String str = c12367h.f52242e;
        if (str != null) {
            boolean z10 = c12367h.f52243f;
            boolean z11 = c12367h.f52244g;
            c12365f.f52225b = str;
            c12365f.f52224a = -1;
            c12365f.f52226c = z10;
            c12365f.f52227d = z11;
        } else {
            int i8 = c12367h.f52241d;
            boolean z12 = c12367h.f52243f;
            boolean z13 = c12367h.f52244g;
            c12365f.f52224a = i8;
            c12365f.f52225b = null;
            c12365f.f52226c = z12;
            c12365f.f52227d = z13;
        }
        String str2 = c12365f.f52225b;
        if (str2 == null) {
            return new C12366G(z8, z9, c12365f.f52224a, c12365f.f52226c, c12365f.f52227d, c12365f.f52228e, c12365f.f52229f);
        }
        boolean z14 = c12365f.f52226c;
        boolean z15 = c12365f.f52227d;
        int i9 = c12365f.f52228e;
        int i10 = c12365f.f52229f;
        int i11 = AbstractC12403y.f52354u;
        C12366G c12366g = new C12366G(z8, z9, "android-app://androidx.navigation/".concat(str2).hashCode(), z14, z15, i9, i10);
        c12366g.f52237h = str2;
        return c12366g;
    }

    /* renamed from: n0 */
    public static final LinkedHashMap m16135n0(String str) {
        AbstractC5444k.m9028h(str, "raw");
        AbstractC11857n m19040d = AbstractC11847d.f50142d.m19040d(str);
        AbstractC5444k.m9026f(m19040d, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        Object obj = ((C11869z) m19040d).get("titles");
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        Set<Map.Entry> entrySet = ((C11869z) obj).f50184m.entrySet();
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(entrySet, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Map.Entry entry : entrySet) {
            String str2 = (String) entry.getKey();
            AbstractC11857n abstractC11857n = (AbstractC11857n) entry.getValue();
            Integer m12394L0 = AbstractC7056w.m12394L0(str2);
            if (m12394L0 == null) {
                throw new IllegalArgumentException("Bad id ".concat(str2).toString());
            }
            int intValue = m12394L0.intValue();
            AbstractC5444k.m9026f(abstractC11857n, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
            int parseInt = Integer.parseInt(((AbstractC11841E) abstractC11857n).mo19035a());
            if (intValue <= 0 || parseInt <= 0) {
                throw new IllegalArgumentException("Bad entry ".concat(str2).toString());
            }
            linkedHashMap.put(Integer.valueOf(intValue), Integer.valueOf(parseInt));
        }
        return linkedHashMap;
    }

    /* renamed from: o0 */
    public static final Set m16136o0(String str) {
        AbstractC5444k.m9028h(str, "text");
        C11846c c11846c = AbstractC11847d.f50142d;
        c11846c.getClass();
        List list = (List) c11846c.m19038b(str, new C11588d(C11561E.f49173a, 0));
        if (!list.isEmpty() && list.size() <= 100000) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (((Number) it.next()).intValue() > 0) {
                    }
                }
            }
            return AbstractC1147p.m2337w1(list);
        }
        throw new IllegalArgumentException(AbstractC0203L.m513n("Invalid dub index: ", list.size(), " ids").toString());
    }

    /* renamed from: p0 */
    public static final void m16137p0(C11837A c11837a, String str, Boolean bool) {
        AbstractC5444k.m9028h(c11837a, "<this>");
        AbstractC5444k.m9028h(str, "key");
        C11557A c11557a = AbstractC11858o.f50173a;
        c11837a.m19034b(str, new C11863t(bool, false, null));
    }

    /* renamed from: q0 */
    public static final void m16138q0(C11837A c11837a, String str, Number number) {
        AbstractC5444k.m9028h(c11837a, "<this>");
        AbstractC5444k.m9028h(str, "key");
        c11837a.m19034b(str, AbstractC11858o.m19044a(number));
    }

    /* renamed from: r0 */
    public static final void m16139r0(C11837A c11837a, String str, String str2) {
        AbstractC5444k.m9028h(c11837a, "<this>");
        AbstractC5444k.m9028h(str, "key");
        c11837a.m19034b(str, AbstractC11858o.m19045b(str2));
    }

    /* renamed from: s0 */
    public static final C11420J m16140s0(C11428g c11428g, C5155q c5155q) {
        C10539o c10539o;
        InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
        float f8 = c11428g.f48541j;
        boolean m8518f = c5155q.m8518f((Float.floatToRawIntBits(interfaceC6447b.mo615b()) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32));
        Object m8497O = c5155q.m8497O();
        if (m8518f || m8497O == C5145l.f20694a) {
            C11425d c11425d = new C11425d();
            m16119V(c11425d, c11428g.f48537f);
            long m16043J = AbstractC10102f.m16043J(interfaceC6447b.mo627y(c11428g.f48533b), interfaceC6447b.mo627y(c11428g.f48534c));
            float f9 = c11428g.f48535d;
            if (Float.isNaN(f9)) {
                f9 = C10336f.m16555e(m16043J);
            }
            float f10 = c11428g.f48536e;
            if (Float.isNaN(f10)) {
                f10 = C10336f.m16552b(m16043J);
            }
            long m16043J2 = AbstractC10102f.m16043J(f9, f10);
            C11420J c11420j = new C11420J(c11425d);
            long j8 = c11428g.f48538g;
            if (j8 != 16) {
                int i8 = Build.VERSION.SDK_INT;
                int i9 = c11428g.f48539h;
                c10539o = new C10539o(j8, i9, i8 >= 29 ? C10540p.f44706a.m17056a(j8, i9) : new PorterDuffColorFilter(AbstractC10513V.m16884E(j8), AbstractC10513V.m16886G(i9)));
            } else {
                c10539o = null;
            }
            c11420j.f48461q.setValue(new C10336f(m16043J));
            c11420j.f48462r.setValue(Boolean.valueOf(c11428g.f48540i));
            C11416F c11416f = c11420j.f48463s;
            c11416f.f48443g.setValue(c10539o);
            c11416f.f48445i.setValue(new C10336f(m16043J2));
            c11416f.f48439c = c11428g.f48532a;
            c5155q.m8525i0(c11420j);
            m8497O = c11420j;
        }
        return (C11420J) m8497O;
    }

    /* renamed from: t0 */
    public static final boolean m16141t0(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !view.hasFocus()) {
            return view.requestFocus(num.intValue(), rect);
        }
        if (view instanceof C1660z) {
            return view.requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View findNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return findNextFocusFromRect != null ? findNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
        return findNextFocus != null ? findNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    /* renamed from: u0 */
    public static final InterfaceC7738q m16142u0(InterfaceC7738q interfaceC7738q, float f8) {
        return (f8 == 1.0f && f8 == 1.0f) ? interfaceC7738q : AbstractC6096a.m10267b(interfaceC7738q, f8, f8, 0.0f, 0.0f, 0.0f, null, false, 131068);
    }

    /* renamed from: v0 */
    public static final Object m16143v0(C10222t c10222t, C10222t c10222t2, InterfaceC5044e interfaceC5044e) {
        Object c7707t;
        Object m13345d0;
        try {
            AbstractC5433A.m9010d(2, interfaceC5044e);
            c7707t = interfaceC5044e.mo3i(c10222t2, c10222t);
        } catch (Throwable th) {
            c7707t = new C7707t(th, false);
        }
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        if (c7707t == enumC2975a || (m13345d0 = c10222t.m13345d0(c7707t)) == AbstractC7635F.f31452e) {
            return enumC2975a;
        }
        if (m13345d0 instanceof C7707t) {
            throw ((C7707t) m13345d0).f31547a;
        }
        return AbstractC7635F.m13214F(m13345d0);
    }

    /* renamed from: w0 */
    public static final Integer m16144w0(int i8) {
        if (i8 == 5) {
            return 33;
        }
        if (i8 == 6) {
            return 130;
        }
        if (i8 == 3) {
            return 17;
        }
        if (i8 == 4) {
            return 66;
        }
        if (i8 == 1) {
            return 2;
        }
        return i8 == 2 ? 1 : null;
    }

    /* renamed from: x0 */
    public static final C10243b m16145x0(int i8) {
        if (i8 == 1) {
            return new C10243b(2);
        }
        if (i8 == 2) {
            return new C10243b(1);
        }
        if (i8 == 17) {
            return new C10243b(3);
        }
        if (i8 == 33) {
            return new C10243b(5);
        }
        if (i8 == 66) {
            return new C10243b(4);
        }
        if (i8 != 130) {
            return null;
        }
        return new C10243b(6);
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: A */
    public void mo16146A(C11576U c11576u, int i8, char c6) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        mo16151Z(c11576u, i8);
        mo15814z(c6);
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: B */
    public void mo16147B(SerialDescriptor serialDescriptor, int i8, long j8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        mo16151Z(serialDescriptor, i8);
        mo15813w(j8);
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: C */
    public void mo16148C(SerialDescriptor serialDescriptor, int i8, boolean z8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        mo16151Z(serialDescriptor, i8);
        mo15807l(z8);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: D */
    public void mo15799D(String str) {
        AbstractC5444k.m9028h(str, "value");
        m16152a0(str);
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: E */
    public void mo16149E(SerialDescriptor serialDescriptor, int i8, String str) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC5444k.m9028h(str, "value");
        mo16151Z(serialDescriptor, i8);
        mo15799D(str);
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: F */
    public void mo16150F(SerialDescriptor serialDescriptor, int i8, KSerializer kSerializer, Object obj) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC5444k.m9028h(kSerializer, "serializer");
        mo16151Z(serialDescriptor, i8);
        AbstractC8970b.m15030o(this, kSerializer, obj);
    }

    /* renamed from: Z */
    public void mo16151Z(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: a */
    public InterfaceC11322b mo15800a(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return this;
    }

    /* renamed from: a0 */
    public void m16152a0(Object obj) {
        AbstractC5444k.m9028h(obj, "value");
        throw new C10808d("Non-serializable " + AbstractC5458y.m9035a(obj.getClass()) + " is not supported by " + AbstractC5458y.m9035a(getClass()) + " encoder");
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: b */
    public void mo16153b(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: e */
    public void mo15802e() {
        throw new C10808d("'null' is not supported by default");
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: f */
    public void mo15803f(double d8) {
        m16152a0(Double.valueOf(d8));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: g */
    public void mo15804g(short s7) {
        m16152a0(Short.valueOf(s7));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: h */
    public InterfaceC11322b mo15805h(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return mo15800a(serialDescriptor);
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: i */
    public void mo16154i(SerialDescriptor serialDescriptor, int i8, KSerializer kSerializer, Object obj) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC5444k.m9028h(kSerializer, "serializer");
        mo16151Z(serialDescriptor, i8);
        mo15811s(kSerializer, obj);
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: j */
    public void mo16155j(C11576U c11576u, int i8, short s7) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        mo16151Z(c11576u, i8);
        mo15804g(s7);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: k */
    public void mo15806k(byte b8) {
        m16152a0(Byte.valueOf(b8));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: l */
    public void mo15807l(boolean z8) {
        m16152a0(Boolean.valueOf(z8));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: m */
    public void mo15808m(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "enumDescriptor");
        m16152a0(Integer.valueOf(i8));
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: n */
    public boolean mo16156n(SerialDescriptor serialDescriptor, int i8) {
        AbstractC6773z.m12097y(serialDescriptor);
        return true;
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: o */
    public Encoder mo16157o(C11576U c11576u, int i8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        mo16151Z(c11576u, i8);
        return mo15810q(c11576u.mo15783k(i8));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: p */
    public void mo15809p(int i8) {
        m16152a0(Integer.valueOf(i8));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: q */
    public Encoder mo15810q(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return this;
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: r */
    public void mo16158r(int i8, int i9, SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        mo16151Z(serialDescriptor, i8);
        mo15809p(i9);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: s */
    public void mo15811s(KSerializer kSerializer, Object obj) {
        AbstractC5444k.m9028h(kSerializer, "serializer");
        kSerializer.serialize(this, obj);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: t */
    public void mo15812t(float f8) {
        m16152a0(Float.valueOf(f8));
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: u */
    public void mo16159u(C11576U c11576u, int i8, float f8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        mo16151Z(c11576u, i8);
        mo15812t(f8);
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: v */
    public void mo16160v(SerialDescriptor serialDescriptor, int i8, double d8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        mo16151Z(serialDescriptor, i8);
        mo15803f(d8);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: w */
    public void mo15813w(long j8) {
        m16152a0(Long.valueOf(j8));
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: y */
    public void mo16161y(C11576U c11576u, int i8, byte b8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        mo16151Z(c11576u, i8);
        mo15806k(b8);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: z */
    public void mo15814z(char c6) {
        m16152a0(Character.valueOf(c6));
    }
}
