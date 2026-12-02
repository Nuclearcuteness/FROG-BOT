package p070I0;

import android.R;
import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.p231ui.focus.C6094b;
import androidx.lifecycle.EnumC6223p;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import p008B.AbstractC0203L;
import p009B0.C0307x;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p044F0.AbstractC1022e0;
import p044F0.InterfaceC1041r;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p058G5.AbstractC1302e;
import p062H0.AbstractC1383g0;
import p062H0.C1351G;
import p062H0.C1410u;
import p085J7.AbstractC1957d;
import p085J7.AbstractC1965l;
import p106M1.AbstractC2997b;
import p121O0.AbstractC3222j;
import p121O0.AbstractC3233u;
import p121O0.C3213a;
import p121O0.C3214b;
import p121O0.C3216d;
import p121O0.C3218f;
import p121O0.C3219g;
import p121O0.C3220h;
import p121O0.C3221i;
import p121O0.C3223k;
import p121O0.C3228p;
import p121O0.C3231s;
import p121O0.C3235w;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p130P0.EnumC3490a;
import p137Q0.AbstractC3626g;
import p137Q0.AbstractC3632m;
import p137Q0.C3608D;
import p137Q0.C3613I;
import p137Q0.C3618N;
import p137Q0.C3619O;
import p137Q0.C3623d;
import p137Q0.C3625f;
import p137Q0.C3631l;
import p140Q3.AbstractC3656a;
import p153R7.AbstractC4002a;
import p174U3.AbstractC4759u;
import p180V0.C4867p;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p207Y0.C5714e;
import p213Y6.AbstractC5779a;
import p235b1.C6301c;
import p235b1.C6308j;
import p235b1.C6310l;
import p235b1.C6312n;
import p235b1.InterfaceC6311m;
import p241b7.C6429a;
import p244c1.InterfaceC6447b;
import p247c4.C6491A;
import p269f1.AbstractC7080g;
import p300i5.AbstractC7972S3;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p350o0.C10334d;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p384s.AbstractC10813D;
import p384s.AbstractC10819J;
import p384s.C10818I;
import p384s.C10837q;
import p384s.C10843w;
import p392t.AbstractC10901a;
import p394t1.AbstractC10944h;
import p401u1.C11209d;
import p401u1.C11212g;

/* renamed from: I0.F */
/* loaded from: classes.dex */
public final class C1539F extends C0307x {

    /* renamed from: o */
    public final /* synthetic */ C1556L f5394o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1539F(C1556L c1556l) {
        super(25);
        this.f5394o = c1556l;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0186, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x0698, code lost:
    
        if (r0 != 16) goto L525;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0358  */
    @Override // p009B0.C0307x
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo717I(int i8, int i9, Bundle bundle) {
        C3228p c3228p;
        int i10;
        int i11;
        int i12;
        C3613I m3490u;
        InterfaceC5040a interfaceC5040a;
        int i13;
        int i14;
        InterfaceC5040a interfaceC5040a2;
        InterfaceC5040a interfaceC5040a3;
        InterfaceC5040a interfaceC5040a4;
        float f8;
        int i15;
        C3213a c3213a;
        InterfaceC5040a interfaceC5040a5;
        C3213a c3213a2;
        InterfaceC5040a interfaceC5040a6;
        InterfaceC5042c interfaceC5042c;
        InterfaceC5040a interfaceC5040a7;
        InterfaceC5040a interfaceC5040a8;
        InterfaceC5040a interfaceC5040a9;
        InterfaceC5040a interfaceC5040a10;
        InterfaceC5040a interfaceC5040a11;
        InterfaceC5042c interfaceC5042c2;
        C3213a c3213a3;
        long j8;
        Object obj;
        C3221i c3221i;
        C3221i c3221i2;
        float f9;
        float f10;
        float f11;
        InterfaceC5044e interfaceC5044e;
        InterfaceC5042c interfaceC5042c3;
        InterfaceC5040a interfaceC5040a12;
        InterfaceC5040a interfaceC5040a13;
        InterfaceC5040a interfaceC5040a14;
        InterfaceC5040a interfaceC5040a15;
        InterfaceC5040a interfaceC5040a16;
        CharSequence charSequence;
        C1556L c1556l = this.f5394o;
        C1596d1 c1596d1 = (C1596d1) c1556l.m3321t().m17424f(i8);
        if (c1596d1 != null && (c3228p = c1596d1.f5629a) != null) {
            AbstractC1588b abstractC1588b = null;
            abstractC1588b = null;
            abstractC1588b = null;
            abstractC1588b = null;
            abstractC1588b = null;
            C1660z c1660z = c1556l.f5471d;
            if (i9 == 64) {
                AccessibilityManager accessibilityManager = c1556l.f5474g;
                if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i10 = c1556l.f5481n) == i8) {
                    return false;
                }
                if (i10 != Integer.MIN_VALUE) {
                    C1556L.m3295H(c1556l, i10, 65536, null, 12);
                }
                c1556l.f5481n = i8;
                c1660z.invalidate();
                C1556L.m3295H(c1556l, i8, 32768, null, 12);
                return true;
            }
            if (i9 == 128) {
                if (c1556l.f5481n != i8) {
                    return false;
                }
                c1556l.f5481n = Integer.MIN_VALUE;
                c1556l.f5482o = null;
                c1660z.invalidate();
                C1556L.m3295H(c1556l, i8, 65536, null, 12);
                return true;
            }
            C3223k c3223k = c3228p.f11631d;
            int i16 = c3228p.f11634g;
            LinkedHashMap linkedHashMap = c3223k.f11622m;
            if (i9 == 256 || i9 == 512) {
                if (bundle != null) {
                    int i17 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                    boolean z8 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                    boolean z9 = i9 == 256;
                    Integer num = c1556l.f5489v;
                    if (num == null || i16 != num.intValue()) {
                        c1556l.f5488u = -1;
                        c1556l.f5489v = Integer.valueOf(i16);
                    }
                    String m3298w = C1556L.m3298w(c3228p);
                    if (m3298w != null && m3298w.length() != 0) {
                        String m3298w2 = C1556L.m3298w(c3228p);
                        if (m3298w2 != null && m3298w2.length() != 0) {
                            if (i17 == 1) {
                                C1591c m13603r = AbstractC7972S3.m13603r(c1660z.getContext().getResources().getConfiguration().locale);
                                m13603r.mo3520l(m3298w2);
                                abstractC1588b = m13603r;
                            } else if (i17 != 2) {
                                if (i17 != 4) {
                                    if (i17 == 8) {
                                        C1597e m4125v = AbstractC1965l.m4125v();
                                        m4125v.mo3520l(m3298w2);
                                        abstractC1588b = m4125v;
                                    }
                                }
                                if (linkedHashMap.containsKey(AbstractC3222j.f11596a) && (m3490u = AbstractC1577W.m3490u(c3223k)) != null) {
                                    if (i17 == 4) {
                                        C1591c m2694B = AbstractC1302e.m2694B();
                                        m2694B.m3528q(m3298w2, m3490u);
                                        abstractC1588b = m2694B;
                                    } else {
                                        C1594d m4083r = AbstractC1957d.m4083r();
                                        m4083r.m3534q(m3298w2, m3490u, c3228p);
                                        abstractC1588b = m4083r;
                                    }
                                }
                            } else {
                                C1591c m6776A = AbstractC3656a.m6776A(c1660z.getContext().getResources().getConfiguration().locale);
                                m6776A.mo3520l(m3298w2);
                                abstractC1588b = m6776A;
                            }
                        }
                        if (abstractC1588b != null) {
                            int m3319r = c1556l.m3319r(c3228p);
                            if (m3319r == -1) {
                                m3319r = z9 ? 0 : m3298w.length();
                            }
                            int[] mo3514f = z9 ? abstractC1588b.mo3514f(m3319r) : abstractC1588b.mo3522n(m3319r);
                            if (mo3514f != null) {
                                int i18 = mo3514f[0];
                                int i19 = mo3514f[1];
                                if (z8 && !linkedHashMap.containsKey(C3231s.f11656a) && linkedHashMap.containsKey(C3231s.f11679x)) {
                                    i11 = c1556l.m3320s(c3228p);
                                    if (i11 == -1) {
                                        i11 = z9 ? i18 : i19;
                                    }
                                    i12 = z9 ? i19 : i18;
                                } else {
                                    i11 = z9 ? i19 : i18;
                                    i12 = i11;
                                }
                                c1556l.f5493z = new C1545H(c3228p, z9 ? 256 : Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, i17, i18, i19, SystemClock.uptimeMillis());
                                c1556l.m3308N(c3228p, i11, i12, true);
                                return true;
                            }
                        }
                    }
                }
            } else if (i9 == 16384) {
                Object obj2 = linkedHashMap.get(AbstractC3222j.f11610o);
                C3213a c3213a4 = (C3213a) (obj2 != null ? obj2 : null);
                if (c3213a4 != null && (interfaceC5040a = (InterfaceC5040a) c3213a4.f11579b) != null) {
                    return ((Boolean) interfaceC5040a.mo15a()).booleanValue();
                }
            } else {
                if (i9 == 131072) {
                    if (bundle != null) {
                        i13 = -1;
                        i14 = bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1);
                    } else {
                        i13 = -1;
                        i14 = -1;
                    }
                    boolean m3308N = c1556l.m3308N(c3228p, i14, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", i13) : -1, false);
                    if (m3308N) {
                        C1556L.m3295H(c1556l, c1556l.m3299D(i16), 0, null, 12);
                    }
                    return m3308N;
                }
                if (AbstractC1577W.m3483i(c3228p)) {
                    if (i9 == 1) {
                        Object obj3 = linkedHashMap.get(AbstractC3222j.f11616u);
                        C3213a c3213a5 = (C3213a) (obj3 != null ? obj3 : null);
                        if (c3213a5 != null && (interfaceC5040a2 = (InterfaceC5040a) c3213a5.f11579b) != null) {
                            return ((Boolean) interfaceC5040a2.mo15a()).booleanValue();
                        }
                    } else if (i9 != 2) {
                        switch (i9) {
                            case 16:
                                Object obj4 = linkedHashMap.get(AbstractC3222j.f11597b);
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                C3213a c3213a6 = (C3213a) obj4;
                                Boolean bool = (c3213a6 == null || (interfaceC5040a3 = (InterfaceC5040a) c3213a6.f11579b) == null) ? null : (Boolean) interfaceC5040a3.mo15a();
                                C1556L.m3295H(c1556l, i8, 1, null, 12);
                                if (bool != null) {
                                    return bool.booleanValue();
                                }
                                break;
                            case 32:
                                Object obj5 = linkedHashMap.get(AbstractC3222j.f11598c);
                                C3213a c3213a7 = (C3213a) (obj5 != null ? obj5 : null);
                                if (c3213a7 != null && (interfaceC5040a4 = (InterfaceC5040a) c3213a7.f11579b) != null) {
                                    return ((Boolean) interfaceC5040a4.mo15a()).booleanValue();
                                }
                                break;
                            case 4096:
                            case 8192:
                                boolean z10 = i9 == 4096;
                                boolean z11 = i9 == 8192;
                                boolean z12 = i9 == 16908345;
                                boolean z13 = i9 == 16908347;
                                boolean z14 = i9 == 16908344;
                                boolean z15 = i9 == 16908346;
                                boolean z16 = z12 || z13 || z10 || z11;
                                boolean z17 = z14 || z15 || z10 || z11;
                                if (z10 || z11) {
                                    Object obj6 = linkedHashMap.get(C3231s.f11658c);
                                    if (obj6 == null) {
                                        obj6 = null;
                                    }
                                    C3219g c3219g = (C3219g) obj6;
                                    Object obj7 = linkedHashMap.get(AbstractC3222j.f11602g);
                                    if (obj7 == null) {
                                        obj7 = null;
                                    }
                                    C3213a c3213a8 = (C3213a) obj7;
                                    if (c3219g != null && c3213a8 != null) {
                                        C6429a c6429a = c3219g.f11589b;
                                        float floatValue = ((Number) c6429a.m11001a()).floatValue();
                                        float floatValue2 = ((Number) c6429a.m11002b()).floatValue();
                                        if (floatValue < floatValue2) {
                                            floatValue = floatValue2;
                                        }
                                        float floatValue3 = ((Number) c6429a.m11002b()).floatValue();
                                        float floatValue4 = ((Number) c6429a.m11001a()).floatValue();
                                        if (floatValue3 > floatValue4) {
                                            floatValue3 = floatValue4;
                                        }
                                        int i20 = c3219g.f11590c;
                                        if (i20 > 0) {
                                            f8 = floatValue - floatValue3;
                                            i15 = i20 + 1;
                                        } else {
                                            f8 = floatValue - floatValue3;
                                            i15 = 20;
                                        }
                                        float f12 = f8 / i15;
                                        if (z11) {
                                            f12 = -f12;
                                        }
                                        InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) c3213a8.f11579b;
                                        if (interfaceC5042c4 != null) {
                                            return ((Boolean) interfaceC5042c4.mo350c(Float.valueOf(c3219g.f11588a + f12))).booleanValue();
                                        }
                                    }
                                }
                                C10334d m2126d = AbstractC1022e0.m2126d((C1410u) c3228p.f11630c.f4651J.f4808c);
                                long m16043J = AbstractC10102f.m16043J(m2126d.m16543d(), m2126d.m16542c());
                                ArrayList arrayList = new ArrayList();
                                Object obj8 = linkedHashMap.get(AbstractC3222j.f11595A);
                                if (obj8 == null) {
                                    obj8 = null;
                                }
                                C3213a c3213a9 = (C3213a) obj8;
                                Float f13 = (c3213a9 == null || (interfaceC5042c = (InterfaceC5042c) c3213a9.f11579b) == null || !((Boolean) interfaceC5042c.mo350c(arrayList)).booleanValue()) ? null : (Float) arrayList.get(0);
                                Object obj9 = linkedHashMap.get(AbstractC3222j.f11599d);
                                if (obj9 == null) {
                                    obj9 = null;
                                }
                                C3213a c3213a10 = (C3213a) obj9;
                                if (c3213a10 != null) {
                                    Object obj10 = linkedHashMap.get(C3231s.f11670o);
                                    if (obj10 == null) {
                                        obj10 = null;
                                    }
                                    C3221i c3221i3 = (C3221i) obj10;
                                    InterfaceC0906e interfaceC0906e = c3213a10.f11579b;
                                    if (c3221i3 != null && z16) {
                                        float floatValue5 = f13 != null ? f13.floatValue() : C10336f.m16555e(m16043J);
                                        if (z12 || z11) {
                                            floatValue5 = -floatValue5;
                                        }
                                        if (c3221i3.f11594c) {
                                            floatValue5 = -floatValue5;
                                        }
                                        if (AbstractC1577W.m3484o(c3228p) && (z12 || z13)) {
                                            floatValue5 = -floatValue5;
                                        }
                                        if (C1556L.m3292A(c3221i3, floatValue5)) {
                                            C3235w c3235w = AbstractC3222j.f11619x;
                                            if (linkedHashMap.containsKey(c3235w) || linkedHashMap.containsKey(AbstractC3222j.f11621z)) {
                                                if (floatValue5 > 0.0f) {
                                                    Object obj11 = linkedHashMap.get(AbstractC3222j.f11621z);
                                                    c3213a2 = (C3213a) (obj11 != null ? obj11 : null);
                                                } else {
                                                    Object obj12 = linkedHashMap.get(c3235w);
                                                    c3213a2 = (C3213a) (obj12 != null ? obj12 : null);
                                                }
                                                if (c3213a2 != null && (interfaceC5040a6 = (InterfaceC5040a) c3213a2.f11579b) != null) {
                                                    return ((Boolean) interfaceC5040a6.mo15a()).booleanValue();
                                                }
                                            } else {
                                                InterfaceC5044e interfaceC5044e2 = (InterfaceC5044e) interfaceC0906e;
                                                if (interfaceC5044e2 != null) {
                                                    return ((Boolean) interfaceC5044e2.mo3i(Float.valueOf(floatValue5), Float.valueOf(0.0f))).booleanValue();
                                                }
                                            }
                                        }
                                    }
                                    Object obj13 = linkedHashMap.get(C3231s.f11671p);
                                    if (obj13 == null) {
                                        obj13 = null;
                                    }
                                    C3221i c3221i4 = (C3221i) obj13;
                                    if (c3221i4 != null && z17) {
                                        float floatValue6 = f13 != null ? f13.floatValue() : C10336f.m16552b(m16043J);
                                        if (z14 || z11) {
                                            floatValue6 = -floatValue6;
                                        }
                                        if (c3221i4.f11594c) {
                                            floatValue6 = -floatValue6;
                                        }
                                        if (C1556L.m3292A(c3221i4, floatValue6)) {
                                            C3235w c3235w2 = AbstractC3222j.f11618w;
                                            if (linkedHashMap.containsKey(c3235w2) || linkedHashMap.containsKey(AbstractC3222j.f11620y)) {
                                                if (floatValue6 > 0.0f) {
                                                    Object obj14 = linkedHashMap.get(AbstractC3222j.f11620y);
                                                    c3213a = (C3213a) (obj14 != null ? obj14 : null);
                                                } else {
                                                    Object obj15 = linkedHashMap.get(c3235w2);
                                                    c3213a = (C3213a) (obj15 != null ? obj15 : null);
                                                }
                                                if (c3213a != null && (interfaceC5040a5 = (InterfaceC5040a) c3213a.f11579b) != null) {
                                                    return ((Boolean) interfaceC5040a5.mo15a()).booleanValue();
                                                }
                                            } else {
                                                InterfaceC5044e interfaceC5044e3 = (InterfaceC5044e) interfaceC0906e;
                                                if (interfaceC5044e3 != null) {
                                                    return ((Boolean) interfaceC5044e3.mo3i(Float.valueOf(0.0f), Float.valueOf(floatValue6))).booleanValue();
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            case 32768:
                                Object obj16 = linkedHashMap.get(AbstractC3222j.f11612q);
                                C3213a c3213a11 = (C3213a) (obj16 != null ? obj16 : null);
                                if (c3213a11 != null && (interfaceC5040a7 = (InterfaceC5040a) c3213a11.f11579b) != null) {
                                    return ((Boolean) interfaceC5040a7.mo15a()).booleanValue();
                                }
                                break;
                            case 65536:
                                Object obj17 = linkedHashMap.get(AbstractC3222j.f11611p);
                                C3213a c3213a12 = (C3213a) (obj17 != null ? obj17 : null);
                                if (c3213a12 != null && (interfaceC5040a8 = (InterfaceC5040a) c3213a12.f11579b) != null) {
                                    return ((Boolean) interfaceC5040a8.mo15a()).booleanValue();
                                }
                                break;
                            case 262144:
                                Object obj18 = linkedHashMap.get(AbstractC3222j.f11613r);
                                C3213a c3213a13 = (C3213a) (obj18 != null ? obj18 : null);
                                if (c3213a13 != null && (interfaceC5040a9 = (InterfaceC5040a) c3213a13.f11579b) != null) {
                                    return ((Boolean) interfaceC5040a9.mo15a()).booleanValue();
                                }
                                break;
                            case 524288:
                                Object obj19 = linkedHashMap.get(AbstractC3222j.f11614s);
                                C3213a c3213a14 = (C3213a) (obj19 != null ? obj19 : null);
                                if (c3213a14 != null && (interfaceC5040a10 = (InterfaceC5040a) c3213a14.f11579b) != null) {
                                    return ((Boolean) interfaceC5040a10.mo15a()).booleanValue();
                                }
                                break;
                            case 1048576:
                                Object obj20 = linkedHashMap.get(AbstractC3222j.f11615t);
                                C3213a c3213a15 = (C3213a) (obj20 != null ? obj20 : null);
                                if (c3213a15 != null && (interfaceC5040a11 = (InterfaceC5040a) c3213a15.f11579b) != null) {
                                    return ((Boolean) interfaceC5040a11.mo15a()).booleanValue();
                                }
                                break;
                            case 2097152:
                                String string = bundle != null ? bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                                Object obj21 = linkedHashMap.get(AbstractC3222j.f11604i);
                                if (obj21 == null) {
                                    obj21 = null;
                                }
                                C3213a c3213a16 = (C3213a) obj21;
                                if (c3213a16 != null && (interfaceC5042c2 = (InterfaceC5042c) c3213a16.f11579b) != null) {
                                    if (string == null) {
                                        string = "";
                                    }
                                    return ((Boolean) interfaceC5042c2.mo350c(new C3625f(string, null, 6))).booleanValue();
                                }
                                break;
                            case R.id.accessibilityActionShowOnScreen:
                                C3228p m5623j = c3228p.m5623j();
                                if (m5623j != null) {
                                    Object obj22 = m5623j.f11631d.f11622m.get(AbstractC3222j.f11599d);
                                    if (obj22 == null) {
                                        obj22 = null;
                                    }
                                    c3213a3 = (C3213a) obj22;
                                    while (m5623j != null && c3213a3 == null) {
                                        m5623j = m5623j.m5623j();
                                        if (m5623j != null) {
                                            Object obj23 = m5623j.f11631d.f11622m.get(AbstractC3222j.f11599d);
                                            if (obj23 == null) {
                                                obj23 = null;
                                            }
                                            c3213a3 = (C3213a) obj23;
                                        }
                                    }
                                    if (m5623j != null) {
                                        C1351G c1351g = m5623j.f11630c;
                                        C10334d m2126d2 = AbstractC1022e0.m2126d((C1410u) c1351g.f4651J.f4808c);
                                        InterfaceC1041r mo2091i = ((C1410u) c1351g.f4651J.f4808c).mo2091i();
                                        C10334d m16548i = m2126d2.m16548i(mo2091i != null ? ((AbstractC1383g0) mo2091i).mo2085L(0L) : 0L);
                                        AbstractC1383g0 m5617c = c3228p.m5617c();
                                        if (m5617c != null) {
                                            if (!m5617c.mo2825K0().f31637y) {
                                                m5617c = null;
                                            }
                                            if (m5617c != null) {
                                                j8 = m5617c.mo2085L(0L);
                                                AbstractC1383g0 m5617c2 = c3228p.m5617c();
                                                C10334d m16111N = AbstractC10108l.m16111N(j8, AbstractC3487a.m6335h0(m5617c2 != null ? m5617c2.f3640o : 0L));
                                                C3235w c3235w3 = C3231s.f11670o;
                                                LinkedHashMap linkedHashMap2 = m5623j.f11631d.f11622m;
                                                obj = linkedHashMap2.get(c3235w3);
                                                if (obj == null) {
                                                    obj = null;
                                                }
                                                c3221i = (C3221i) obj;
                                                Object obj24 = linkedHashMap2.get(C3231s.f11671p);
                                                c3221i2 = (C3221i) (obj24 != null ? obj24 : null);
                                                f9 = m16111N.f44135a - m16548i.f44135a;
                                                f10 = m16111N.f44137c - m16548i.f44137c;
                                                if (Math.signum(f9) == Math.signum(f10)) {
                                                    f9 = 0.0f;
                                                } else if (Math.abs(f9) >= Math.abs(f10)) {
                                                    f9 = f10;
                                                }
                                                if (c3221i != null && c3221i.f11594c) {
                                                    f9 = -f9;
                                                }
                                                if (AbstractC1577W.m3484o(c3228p)) {
                                                    f9 = -f9;
                                                }
                                                float f14 = m16111N.f44136b - m16548i.f44136b;
                                                float f15 = m16111N.f44138d - m16548i.f44138d;
                                                f11 = Math.signum(f14) != Math.signum(f15) ? Math.abs(f14) < Math.abs(f15) ? f14 : f15 : 0.0f;
                                                if (c3221i2 != null && c3221i2.f11594c) {
                                                    f11 = -f11;
                                                }
                                                if (c3213a3 != null && (interfaceC5044e = (InterfaceC5044e) c3213a3.f11579b) != null) {
                                                    return ((Boolean) interfaceC5044e.mo3i(Float.valueOf(f9), Float.valueOf(f11))).booleanValue();
                                                }
                                            }
                                        }
                                        j8 = 0;
                                        AbstractC1383g0 m5617c22 = c3228p.m5617c();
                                        C10334d m16111N2 = AbstractC10108l.m16111N(j8, AbstractC3487a.m6335h0(m5617c22 != null ? m5617c22.f3640o : 0L));
                                        C3235w c3235w32 = C3231s.f11670o;
                                        LinkedHashMap linkedHashMap22 = m5623j.f11631d.f11622m;
                                        obj = linkedHashMap22.get(c3235w32);
                                        if (obj == null) {
                                        }
                                        c3221i = (C3221i) obj;
                                        Object obj242 = linkedHashMap22.get(C3231s.f11671p);
                                        c3221i2 = (C3221i) (obj242 != null ? obj242 : null);
                                        f9 = m16111N2.f44135a - m16548i.f44135a;
                                        f10 = m16111N2.f44137c - m16548i.f44137c;
                                        if (Math.signum(f9) == Math.signum(f10)) {
                                        }
                                        if (c3221i != null) {
                                            f9 = -f9;
                                        }
                                        if (AbstractC1577W.m3484o(c3228p)) {
                                        }
                                        float f142 = m16111N2.f44136b - m16548i.f44136b;
                                        float f152 = m16111N2.f44138d - m16548i.f44138d;
                                        if (Math.signum(f142) != Math.signum(f152)) {
                                        }
                                        if (c3221i2 != null) {
                                            f11 = -f11;
                                        }
                                        if (c3213a3 != null) {
                                            return ((Boolean) interfaceC5044e.mo3i(Float.valueOf(f9), Float.valueOf(f11))).booleanValue();
                                        }
                                    }
                                }
                                c3213a3 = null;
                                break;
                            case R.id.accessibilityActionSetProgress:
                                if (bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                                    Object obj25 = linkedHashMap.get(AbstractC3222j.f11602g);
                                    C3213a c3213a17 = (C3213a) (obj25 != null ? obj25 : null);
                                    if (c3213a17 != null && (interfaceC5042c3 = (InterfaceC5042c) c3213a17.f11579b) != null) {
                                        return ((Boolean) interfaceC5042c3.mo350c(Float.valueOf(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")))).booleanValue();
                                    }
                                }
                                break;
                            case R.id.accessibilityActionImeEnter:
                                Object obj26 = linkedHashMap.get(AbstractC3222j.f11609n);
                                C3213a c3213a18 = (C3213a) (obj26 != null ? obj26 : null);
                                if (c3213a18 != null && (interfaceC5040a12 = (InterfaceC5040a) c3213a18.f11579b) != null) {
                                    return ((Boolean) interfaceC5040a12.mo15a()).booleanValue();
                                }
                                break;
                            default:
                                switch (i9) {
                                    case R.id.accessibilityActionScrollUp:
                                    case R.id.accessibilityActionScrollLeft:
                                    case R.id.accessibilityActionScrollDown:
                                    case R.id.accessibilityActionScrollRight:
                                        break;
                                    default:
                                        switch (i9) {
                                            case R.id.accessibilityActionPageUp:
                                                Object obj27 = linkedHashMap.get(AbstractC3222j.f11618w);
                                                C3213a c3213a19 = (C3213a) (obj27 != null ? obj27 : null);
                                                if (c3213a19 != null && (interfaceC5040a13 = (InterfaceC5040a) c3213a19.f11579b) != null) {
                                                    return ((Boolean) interfaceC5040a13.mo15a()).booleanValue();
                                                }
                                                break;
                                            case R.id.accessibilityActionPageDown:
                                                Object obj28 = linkedHashMap.get(AbstractC3222j.f11620y);
                                                C3213a c3213a20 = (C3213a) (obj28 != null ? obj28 : null);
                                                if (c3213a20 != null && (interfaceC5040a14 = (InterfaceC5040a) c3213a20.f11579b) != null) {
                                                    return ((Boolean) interfaceC5040a14.mo15a()).booleanValue();
                                                }
                                                break;
                                            case R.id.accessibilityActionPageLeft:
                                                Object obj29 = linkedHashMap.get(AbstractC3222j.f11619x);
                                                C3213a c3213a21 = (C3213a) (obj29 != null ? obj29 : null);
                                                if (c3213a21 != null && (interfaceC5040a15 = (InterfaceC5040a) c3213a21.f11579b) != null) {
                                                    return ((Boolean) interfaceC5040a15.mo15a()).booleanValue();
                                                }
                                                break;
                                            case R.id.accessibilityActionPageRight:
                                                Object obj30 = linkedHashMap.get(AbstractC3222j.f11621z);
                                                C3213a c3213a22 = (C3213a) (obj30 != null ? obj30 : null);
                                                if (c3213a22 != null && (interfaceC5040a16 = (InterfaceC5040a) c3213a22.f11579b) != null) {
                                                    return ((Boolean) interfaceC5040a16.mo15a()).booleanValue();
                                                }
                                                break;
                                            default:
                                                C10818I c10818i = (C10818I) c1556l.f5486s.m17378c(i8);
                                                if (c10818i != null && (charSequence = (CharSequence) c10818i.m17378c(i9)) != null) {
                                                    Object obj31 = linkedHashMap.get(AbstractC3222j.f11617v);
                                                    List list = (List) (obj31 != null ? obj31 : null);
                                                    if (list != null) {
                                                        int size = list.size();
                                                        for (int i21 = 0; i21 < size; i21++) {
                                                            C3216d c3216d = (C3216d) list.get(i21);
                                                            if (AbstractC5444k.m9023c(c3216d.f11585a, charSequence)) {
                                                                return ((Boolean) c3216d.f11586b.mo15a()).booleanValue();
                                                            }
                                                        }
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                }
                        }
                    } else {
                        Object obj32 = linkedHashMap.get(C3231s.f11666k);
                        if (AbstractC5444k.m9023c(obj32 != null ? obj32 : null, Boolean.TRUE)) {
                            ((C6094b) c1660z.getFocusOwner()).m10259a(8, false, true);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p009B0.C0307x
    /* renamed from: p */
    public final void mo737p(int i8, C11212g c11212g, String str, Bundle bundle) {
        this.f5394o.m3311j(i8, c11212g, str, bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:362:0x075e, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r3, java.lang.Boolean.TRUE) == false) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x07a2, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x07a0, code lost:
    
        if (r3 == false) goto L413;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0984  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x09a5  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0a26  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0a30  */
    /* JADX WARN: Type inference failed for: r4v183 */
    /* JADX WARN: Type inference failed for: r4v184, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v188, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v57, types: [java.util.ArrayList] */
    @Override // p009B0.C0307x
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C11212g mo742u(int i8) {
        C11212g c11212g;
        C3220h c3220h;
        C3223k c3223k;
        C11212g c11212g2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        C3220h c3220h2;
        C11212g c11212g3;
        AbstractC7080g m3495z;
        C10843w c10843w;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        String str;
        C1157z c1157z;
        C1157z c1157z2;
        ?? r42;
        C6491A c6491a;
        List list;
        List list2;
        int i9;
        int i10;
        AbstractC2997b mo3697h;
        C1556L c1556l = this.f5394o;
        C1660z c1660z = c1556l.f5471d;
        C1621m viewTreeOwners = c1660z.getViewTreeOwners();
        if (((viewTreeOwners == null || (mo3697h = viewTreeOwners.f5660a.mo3697h()) == null) ? null : mo3697h.mo5283b()) != EnumC6223p.f24876m) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            C11212g c11212g4 = new C11212g(obtain);
            AccessibilityNodeInfo accessibilityNodeInfo3 = c11212g4.f47666a;
            C1596d1 c1596d1 = (C1596d1) c1556l.m3321t().m17424f(i8);
            if (c1596d1 != null) {
                C3228p c3228p = c1596d1.f5629a;
                if (i8 == -1) {
                    Object parentForAccessibility = c1660z.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    c11212g4.f47667b = -1;
                    obtain.setParent(view);
                } else {
                    C3228p m5623j = c3228p.m5623j();
                    Integer valueOf = m5623j != null ? Integer.valueOf(m5623j.f11634g) : null;
                    if (valueOf == null) {
                        AbstractC5779a.m9578V("semanticsNode " + i8 + " has null parent");
                        throw null;
                    }
                    int intValue = valueOf.intValue();
                    if (intValue == c1660z.getSemanticsOwner().m5629a().f11634g) {
                        intValue = -1;
                    }
                    c11212g4.f47667b = intValue;
                    obtain.setParent(c1660z, intValue);
                }
                c11212g4.f47668c = i8;
                obtain.setSource(c1660z, i8);
                obtain.setBoundsInScreen(c1556l.m3312k(c1596d1));
                c11212g4.m18434g("android.view.View");
                if (c3228p.f11631d.f11622m.containsKey(C3231s.f11679x)) {
                    c11212g4.m18434g("android.widget.EditText");
                }
                C3235w c3235w = C3231s.f11676u;
                C3223k c3223k2 = c3228p.f11631d;
                LinkedHashMap linkedHashMap = c3223k2.f11622m;
                if (linkedHashMap.containsKey(c3235w)) {
                    c11212g4.m18434g("android.widget.TextView");
                }
                Object obj = linkedHashMap.get(C3231s.f11674s);
                if (obj == null) {
                    obj = null;
                }
                C3220h c3220h3 = (C3220h) obj;
                if (c3220h3 != null && (c3228p.f11632e || C3228p.m5614h(c3228p, 4).isEmpty())) {
                    int i11 = c3220h3.f11591a;
                    if (i11 == 4) {
                        obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", c1660z.getContext().getResources().getString(com.frogmode.skeleton.R.string.tab));
                    } else if (i11 == 2) {
                        obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", c1660z.getContext().getResources().getString(com.frogmode.skeleton.R.string.switch_role));
                    } else {
                        String m3481A = AbstractC1577W.m3481A(i11);
                        if (i11 != 5 || c3228p.m5626m() || c3223k2.f11623n) {
                            c11212g4.m18434g(m3481A);
                        }
                    }
                }
                obtain.setPackageName(c1660z.getContext().getPackageName());
                boolean m3492w = AbstractC1577W.m3492w(c3228p);
                if (Build.VERSION.SDK_INT >= 24) {
                    obtain.setImportantForAccessibility(m3492w);
                }
                List m5614h = C3228p.m5614h(c3228p, 4);
                int size = m5614h.size();
                int i12 = 0;
                while (i12 < size) {
                    C3228p c3228p2 = (C3228p) m5614h.get(i12);
                    int i13 = size;
                    if (c1556l.m3321t().m17420b(c3228p2.f11634g)) {
                        AbstractC7080g abstractC7080g = c1660z.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(c3228p2.f11630c);
                        int i14 = c3228p2.f11634g;
                        if (i14 != -1) {
                            if (abstractC7080g != null) {
                                obtain.addChild(abstractC7080g);
                            } else {
                                obtain.addChild(c1660z, i14);
                            }
                        }
                    }
                    i12++;
                    size = i13;
                }
                if (i8 == c1556l.f5481n) {
                    accessibilityNodeInfo3.setAccessibilityFocused(true);
                    c11212g4.m18430b(C11209d.f47656d);
                } else {
                    accessibilityNodeInfo3.setAccessibilityFocused(false);
                    c11212g4.m18430b(C11209d.f47655c);
                }
                Object obj2 = c3223k2.f11622m.get(C3231s.f11679x);
                if (obj2 == null) {
                    obj2 = null;
                }
                C3625f c3625f = (C3625f) obj2;
                Object obj3 = c3223k2.f11622m.get(C3231s.f11676u);
                if (obj3 == null) {
                    obj3 = null;
                }
                List list3 = (List) obj3;
                C3625f c3625f2 = list3 != null ? (C3625f) AbstractC1147p.m2301M0(list3) : null;
                if (c3625f == null) {
                    c3625f = c3625f2;
                }
                if (c3625f != null) {
                    c1660z.getFontFamilyResolver();
                    InterfaceC6447b density = c1660z.getDensity();
                    String str2 = c3625f.f13147m;
                    SpannableString spannableString2 = new SpannableString(str2);
                    List list4 = c3625f.f13148n;
                    if (list4 != null) {
                        int size2 = list4.size();
                        str = str2;
                        int i15 = 0;
                        while (i15 < size2) {
                            int i16 = i15;
                            C3623d c3623d = (C3623d) list4.get(i15);
                            int i17 = size2;
                            C3608D c3608d = (C3608D) c3623d.f13143a;
                            C3220h c3220h4 = c3220h3;
                            C3223k c3223k3 = c3223k2;
                            long mo10872b = c3608d.f13072a.mo10872b();
                            InterfaceC6311m interfaceC6311m = c3608d.f13072a;
                            C11212g c11212g5 = c11212g4;
                            AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                            if (!C10548x.m17062d(mo10872b, interfaceC6311m.mo10872b())) {
                                interfaceC6311m = mo10872b != 16 ? new C6301c(mo10872b) : C6310l.f25496a;
                            }
                            long mo10872b2 = interfaceC6311m.mo10872b();
                            int i18 = c3623d.f13144b;
                            int i19 = c3623d.f13145c;
                            AbstractC3488b.m6385a0(spannableString2, mo10872b2, i18, i19);
                            AbstractC3488b.m6387b0(spannableString2, c3608d.f13073b, density, i18, i19);
                            C4871t c4871t = c3608d.f13074c;
                            C4867p c4867p = c3608d.f13075d;
                            if (c4871t == null && c4867p == null) {
                                i10 = 33;
                            } else {
                                if (c4871t == null) {
                                    c4871t = C4871t.f19472s;
                                }
                                StyleSpan styleSpan = new StyleSpan(AbstractC4002a.m7172n(c4867p != null ? c4867p.f19464a : 0, c4871t));
                                i10 = 33;
                                spannableString2.setSpan(styleSpan, i18, i19, 33);
                            }
                            C6308j c6308j = c3608d.f13084m;
                            if (c6308j != null) {
                                int i20 = c6308j.f25494a;
                                if ((i20 | 1) == i20) {
                                    spannableString2.setSpan(new UnderlineSpan(), i18, i19, i10);
                                }
                                if ((i20 | 2) == i20) {
                                    spannableString2.setSpan(new StrikethroughSpan(), i18, i19, i10);
                                }
                            }
                            C6312n c6312n = c3608d.f13081j;
                            if (c6312n != null) {
                                spannableString2.setSpan(new ScaleXSpan(c6312n.f25498a), i18, i19, i10);
                            }
                            AbstractC3488b.m6389c0(spannableString2, c3608d.f13082k, i18, i19);
                            long j8 = c3608d.f13083l;
                            if (j8 != 16) {
                                spannableString2.setSpan(new BackgroundColorSpan(AbstractC10513V.m16884E(j8)), i18, i19, 33);
                            }
                            i15 = i16 + 1;
                            size2 = i17;
                            c3223k2 = c3223k3;
                            c3220h3 = c3220h4;
                            c11212g4 = c11212g5;
                            accessibilityNodeInfo3 = accessibilityNodeInfo4;
                        }
                    } else {
                        str = str2;
                    }
                    c3220h = c3220h3;
                    c3223k = c3223k2;
                    c11212g2 = c11212g4;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    int length = str.length();
                    C1157z c1157z3 = C1157z.f3959m;
                    List list5 = c3625f.f13150p;
                    if (list5 != null) {
                        ?? arrayList = new ArrayList(list5.size());
                        int i21 = 0;
                        for (int size3 = list5.size(); i21 < size3; size3 = i9) {
                            Object obj4 = list5.get(i21);
                            C3623d c3623d2 = (C3623d) obj4;
                            C1157z c1157z4 = c1157z3;
                            if (c3623d2.f13143a instanceof C3619O) {
                                i9 = size3;
                                if (AbstractC3626g.m6749c(0, length, c3623d2.f13144b, c3623d2.f13145c)) {
                                    arrayList.add(obj4);
                                }
                            } else {
                                i9 = size3;
                            }
                            i21++;
                            c1157z3 = c1157z4;
                        }
                        c1157z = c1157z3;
                        c1157z2 = arrayList;
                    } else {
                        c1157z = c1157z3;
                        c1157z2 = c1157z;
                    }
                    int size4 = c1157z2.size();
                    for (int i22 = 0; i22 < size4; i22++) {
                        C3623d c3623d3 = (C3623d) c1157z2.get(i22);
                        spannableString2.setSpan(AbstractC1302e.m2721c0((C3619O) c3623d3.f13143a), c3623d3.f13144b, c3623d3.f13145c, 33);
                    }
                    int length2 = str.length();
                    if (list5 != null) {
                        r42 = new ArrayList(list5.size());
                        int size5 = list5.size();
                        int i23 = 0;
                        while (i23 < size5) {
                            Object obj5 = list5.get(i23);
                            C3623d c3623d4 = (C3623d) obj5;
                            if (c3623d4.f13143a instanceof C3618N) {
                                list2 = list5;
                                if (AbstractC3626g.m6749c(0, length2, c3623d4.f13144b, c3623d4.f13145c)) {
                                    r42.add(obj5);
                                }
                            } else {
                                list2 = list5;
                            }
                            i23++;
                            list5 = list2;
                        }
                    } else {
                        r42 = c1157z;
                    }
                    int size6 = r42.size();
                    int i24 = 0;
                    while (true) {
                        c6491a = c1556l.f5464G;
                        if (i24 >= size6) {
                            break;
                        }
                        C3623d c3623d5 = (C3623d) r42.get(i24);
                        C3618N c3618n = (C3618N) c3623d5.f13143a;
                        WeakHashMap weakHashMap = (WeakHashMap) c6491a.f26214n;
                        Object obj6 = weakHashMap.get(c3618n);
                        if (obj6 == null) {
                            obj6 = new URLSpan(c3618n.m6728a());
                            weakHashMap.put(c3618n, obj6);
                        }
                        spannableString2.setSpan((URLSpan) obj6, c3623d5.f13144b, c3623d5.f13145c, 33);
                        i24++;
                    }
                    List m6744a = c3625f.m6744a(str.length());
                    int size7 = m6744a.size();
                    int i25 = 0;
                    while (i25 < size7) {
                        C3623d c3623d6 = (C3623d) m6744a.get(i25);
                        int i26 = c3623d6.f13144b;
                        int i27 = c3623d6.f13145c;
                        if (i26 != i27) {
                            Object obj7 = c3623d6.f13143a;
                            AbstractC3632m abstractC3632m = (AbstractC3632m) obj7;
                            list = m6744a;
                            if (abstractC3632m instanceof C3631l) {
                                abstractC3632m.getClass();
                                AbstractC5444k.m9026f(obj7, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                                C3631l c3631l = (C3631l) obj7;
                                C3623d c3623d7 = new C3623d(c3631l, i26, i27);
                                WeakHashMap weakHashMap2 = (WeakHashMap) c6491a.f26215o;
                                Object obj8 = weakHashMap2.get(c3623d7);
                                if (obj8 == null) {
                                    obj8 = new URLSpan(c3631l.m6752b());
                                    weakHashMap2.put(c3623d7, obj8);
                                }
                                spannableString2.setSpan((URLSpan) obj8, i26, i27, 33);
                            } else {
                                WeakHashMap weakHashMap3 = (WeakHashMap) c6491a.f26216p;
                                Object obj9 = weakHashMap3.get(c3623d6);
                                if (obj9 == null) {
                                    obj9 = new C5714e(abstractC3632m);
                                    weakHashMap3.put(c3623d6, obj9);
                                }
                                spannableString2.setSpan((ClickableSpan) obj9, i26, i27, 33);
                            }
                        } else {
                            list = m6744a;
                        }
                        i25++;
                        m6744a = list;
                    }
                    spannableString = (SpannableString) C1556L.m3296P(spannableString2);
                } else {
                    c3220h = c3220h3;
                    c3223k = c3223k2;
                    c11212g2 = c11212g4;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    spannableString = null;
                }
                obtain.setText(spannableString);
                C3235w c3235w2 = C3231s.f11652D;
                if (linkedHashMap.containsKey(c3235w2)) {
                    obtain.setContentInvalid(true);
                    Object obj10 = linkedHashMap.get(c3235w2);
                    if (obj10 == null) {
                        obj10 = null;
                    }
                    obtain.setError((CharSequence) obj10);
                }
                String m3322v = c1556l.m3322v(c3228p);
                if (Build.VERSION.SDK_INT >= 30) {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    AbstractC10944h.m17859d(accessibilityNodeInfo2, m3322v);
                } else {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", m3322v);
                }
                obtain.setCheckable(C1556L.m3297u(c3228p));
                Object obj11 = linkedHashMap.get(C3231s.f11650B);
                if (obj11 == null) {
                    obj11 = null;
                }
                EnumC3490a enumC3490a = (EnumC3490a) obj11;
                if (enumC3490a != null) {
                    if (enumC3490a == EnumC3490a.f12672m) {
                        accessibilityNodeInfo2.setChecked(true);
                    } else if (enumC3490a == EnumC3490a.f12673n) {
                        accessibilityNodeInfo2.setChecked(false);
                    }
                }
                Object obj12 = linkedHashMap.get(C3231s.f11649A);
                if (obj12 == null) {
                    obj12 = null;
                }
                Boolean bool = (Boolean) obj12;
                if (bool != null) {
                    boolean booleanValue = bool.booleanValue();
                    if (c3220h == null) {
                        c3220h2 = c3220h;
                    } else {
                        c3220h2 = c3220h;
                        if (c3220h2.f11591a == 4) {
                            obtain.setSelected(booleanValue);
                        }
                    }
                    accessibilityNodeInfo2.setChecked(booleanValue);
                } else {
                    c3220h2 = c3220h;
                }
                C3223k c3223k4 = c3223k;
                if (!c3223k4.f11623n || C3228p.m5614h(c3228p, 4).isEmpty()) {
                    Object obj13 = linkedHashMap.get(C3231s.f11656a);
                    if (obj13 == null) {
                        obj13 = null;
                    }
                    List list6 = (List) obj13;
                    obtain.setContentDescription(list6 != null ? (String) AbstractC1147p.m2301M0(list6) : null);
                }
                Object obj14 = linkedHashMap.get(C3231s.f11675t);
                if (obj14 == null) {
                    obj14 = null;
                }
                String str3 = (String) obj14;
                if (str3 != null) {
                    C3228p c3228p3 = c3228p;
                    while (true) {
                        if (c3228p3 == null) {
                            z12 = false;
                            break;
                        }
                        C3235w c3235w3 = AbstractC3233u.f11683a;
                        C3223k c3223k5 = c3228p3.f11631d;
                        if (c3223k5.f11622m.containsKey(c3235w3)) {
                            z12 = ((Boolean) c3223k5.m5609a(c3235w3)).booleanValue();
                            break;
                        }
                        c3228p3 = c3228p3.m5623j();
                    }
                    if (z12) {
                        obtain.setViewIdResourceName(str3);
                    }
                }
                C3235w c3235w4 = C3231s.f11656a;
                Object obj15 = linkedHashMap.get(C3231s.f11663h);
                if (obj15 == null) {
                    obj15 = null;
                }
                if (((C0900B) obj15) != null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        accessibilityNodeInfo2.setHeading(true);
                    } else {
                        Bundle extras = accessibilityNodeInfo2.getExtras();
                        if (extras != null) {
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-3)) | 2);
                        }
                    }
                }
                obtain.setPassword(linkedHashMap.containsKey(C3231s.f11651C));
                obtain.setEditable(linkedHashMap.containsKey(C3231s.f11654F));
                Object obj16 = linkedHashMap.get(C3231s.f11655G);
                if (obj16 == null) {
                    obj16 = null;
                }
                Integer num = (Integer) obj16;
                obtain.setMaxTextLength(num != null ? num.intValue() : -1);
                obtain.setEnabled(AbstractC1577W.m3483i(c3228p));
                C3235w c3235w5 = C3231s.f11666k;
                obtain.setFocusable(linkedHashMap.containsKey(c3235w5));
                if (obtain.isFocusable()) {
                    obtain.setFocused(((Boolean) c3223k4.m5609a(c3235w5)).booleanValue());
                    if (obtain.isFocused()) {
                        c11212g3 = c11212g2;
                        c11212g3.m18429a(2);
                    } else {
                        c11212g3 = c11212g2;
                        c11212g3.m18429a(1);
                    }
                } else {
                    c11212g3 = c11212g2;
                }
                accessibilityNodeInfo2.setVisibleToUser(AbstractC1577W.m3493x(c3228p));
                Object obj17 = linkedHashMap.get(C3231s.f11665j);
                if (obj17 == null) {
                    obj17 = null;
                }
                if (((C3218f) obj17) != null) {
                    obtain.setLiveRegion(1);
                }
                accessibilityNodeInfo2.setClickable(false);
                Object obj18 = linkedHashMap.get(AbstractC3222j.f11597b);
                if (obj18 == null) {
                    obj18 = null;
                }
                C3213a c3213a = (C3213a) obj18;
                if (c3213a != null) {
                    Object obj19 = linkedHashMap.get(C3231s.f11649A);
                    if (obj19 == null) {
                        obj19 = null;
                    }
                    boolean m9023c = AbstractC5444k.m9023c(obj19, Boolean.TRUE);
                    if (!(c3220h2 != null && c3220h2.f11591a == 4)) {
                        if (!(c3220h2 != null && c3220h2.f11591a == 3)) {
                            z11 = false;
                            accessibilityNodeInfo2.setClickable(z11 || (z11 && !m9023c));
                            if (AbstractC1577W.m3483i(c3228p) && obtain.isClickable()) {
                                c11212g3.m18430b(new C11209d(null, 16, c3213a.f11578a, null));
                            }
                        }
                    }
                    z11 = true;
                    accessibilityNodeInfo2.setClickable(z11 || (z11 && !m9023c));
                    if (AbstractC1577W.m3483i(c3228p)) {
                        c11212g3.m18430b(new C11209d(null, 16, c3213a.f11578a, null));
                    }
                }
                accessibilityNodeInfo2.setLongClickable(false);
                Object obj20 = linkedHashMap.get(AbstractC3222j.f11598c);
                if (obj20 == null) {
                    obj20 = null;
                }
                C3213a c3213a2 = (C3213a) obj20;
                if (c3213a2 != null) {
                    accessibilityNodeInfo2.setLongClickable(true);
                    if (AbstractC1577W.m3483i(c3228p)) {
                        c11212g3.m18430b(new C11209d(null, 32, c3213a2.f11578a, null));
                    }
                }
                Object obj21 = linkedHashMap.get(AbstractC3222j.f11610o);
                if (obj21 == null) {
                    obj21 = null;
                }
                C3213a c3213a3 = (C3213a) obj21;
                if (c3213a3 != null) {
                    c11212g3.m18430b(new C11209d(null, 16384, c3213a3.f11578a, null));
                }
                if (AbstractC1577W.m3483i(c3228p)) {
                    Object obj22 = linkedHashMap.get(AbstractC3222j.f11604i);
                    if (obj22 == null) {
                        obj22 = null;
                    }
                    C3213a c3213a4 = (C3213a) obj22;
                    if (c3213a4 != null) {
                        c11212g3.m18430b(new C11209d(null, 2097152, c3213a4.f11578a, null));
                    }
                    Object obj23 = linkedHashMap.get(AbstractC3222j.f11609n);
                    if (obj23 == null) {
                        obj23 = null;
                    }
                    C3213a c3213a5 = (C3213a) obj23;
                    if (c3213a5 != null) {
                        c11212g3.m18430b(new C11209d(null, R.id.accessibilityActionImeEnter, c3213a5.f11578a, null));
                    }
                    Object obj24 = linkedHashMap.get(AbstractC3222j.f11611p);
                    if (obj24 == null) {
                        obj24 = null;
                    }
                    C3213a c3213a6 = (C3213a) obj24;
                    if (c3213a6 != null) {
                        c11212g3.m18430b(new C11209d(null, 65536, c3213a6.f11578a, null));
                    }
                    Object obj25 = linkedHashMap.get(AbstractC3222j.f11612q);
                    if (obj25 == null) {
                        obj25 = null;
                    }
                    C3213a c3213a7 = (C3213a) obj25;
                    if (c3213a7 != null && obtain.isFocused()) {
                        ClipDescription primaryClipDescription = c1660z.m19799getClipboardManager().f5636a.getPrimaryClipDescription();
                        if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                            c11212g3.m18430b(new C11209d(null, 32768, c3213a7.f11578a, null));
                        }
                    }
                }
                String m3298w = C1556L.m3298w(c3228p);
                if (!(m3298w == null || m3298w.length() == 0)) {
                    obtain.setTextSelection(c1556l.m3320s(c3228p), c1556l.m3319r(c3228p));
                    Object obj26 = linkedHashMap.get(AbstractC3222j.f11603h);
                    if (obj26 == null) {
                        obj26 = null;
                    }
                    C3213a c3213a8 = (C3213a) obj26;
                    c11212g3.m18430b(new C11209d(null, 131072, c3213a8 != null ? c3213a8.f11578a : null, null));
                    c11212g3.m18429a(256);
                    c11212g3.m18429a(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
                    accessibilityNodeInfo2.setMovementGranularities(11);
                    Object obj27 = linkedHashMap.get(C3231s.f11656a);
                    if (obj27 == null) {
                        obj27 = null;
                    }
                    List list7 = (List) obj27;
                    if ((list7 == null || list7.isEmpty()) && linkedHashMap.containsKey(AbstractC3222j.f11596a)) {
                        if (c3223k4.f11622m.containsKey(C3231s.f11679x)) {
                            Object obj28 = c3223k4.f11622m.get(c3235w5);
                            if (obj28 == null) {
                                obj28 = null;
                            }
                        }
                        C1351G m2879s = c3228p.f11630c.m2879s();
                        while (true) {
                            if (m2879s == null) {
                                m2879s = null;
                                break;
                            }
                            C3223k m2875o = m2879s.m2875o();
                            if (m2875o != null && m2875o.f11623n) {
                                if (m2875o.f11622m.containsKey(C3231s.f11679x)) {
                                    break;
                                }
                            }
                            m2879s = m2879s.m2879s();
                        }
                        if (m2879s != null) {
                            C3223k m2875o2 = m2879s.m2875o();
                            if (m2875o2 != null) {
                                Object obj29 = m2875o2.f11622m.get(C3231s.f11666k);
                                if (obj29 == null) {
                                    obj29 = null;
                                }
                                z10 = AbstractC5444k.m9023c(obj29, Boolean.TRUE);
                            } else {
                                z10 = false;
                            }
                        }
                        boolean z13 = false;
                        if (!z13) {
                            accessibilityNodeInfo2.setMovementGranularities(obtain.getMovementGranularities() | 20);
                        }
                    }
                }
                int i28 = Build.VERSION.SDK_INT;
                if (i28 >= 26) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add("androidx.compose.ui.semantics.id");
                    CharSequence m18433f = c11212g3.m18433f();
                    if (!(m18433f == null || m18433f.length() == 0) && linkedHashMap.containsKey(AbstractC3222j.f11596a)) {
                        arrayList2.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (c3223k4.f11622m.containsKey(C3231s.f11675t)) {
                        arrayList2.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (i28 >= 26) {
                        accessibilityNodeInfo2.setAvailableExtraData(arrayList2);
                    }
                }
                Object obj30 = c3223k4.f11622m.get(C3231s.f11658c);
                if (obj30 == null) {
                    obj30 = null;
                }
                C3219g c3219g = (C3219g) obj30;
                if (c3219g != null) {
                    C3235w c3235w6 = AbstractC3222j.f11602g;
                    if (c3223k4.f11622m.containsKey(c3235w6)) {
                        c11212g3.m18434g("android.widget.SeekBar");
                    } else {
                        c11212g3.m18434g("android.widget.ProgressBar");
                    }
                    C3219g c3219g2 = C3219g.f11587d;
                    float f8 = c3219g.f11588a;
                    if (c3219g != c3219g2) {
                        C6429a c6429a = c3219g.f11589b;
                        accessibilityNodeInfo2.setRangeInfo((AccessibilityNodeInfo.RangeInfo) new C0307x(24, AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) c6429a.m11002b()).floatValue(), ((Number) c6429a.m11001a()).floatValue(), f8)).f990n);
                    }
                    if (c3228p.m5624k().f11622m.containsKey(c3235w6) && AbstractC1577W.m3483i(c3228p)) {
                        float floatValue = ((Number) ((C6429a) c3219g.m5607a()).m11001a()).floatValue();
                        float floatValue2 = ((Number) ((C6429a) c3219g.m5607a()).m11002b()).floatValue();
                        if (floatValue < floatValue2) {
                            floatValue = floatValue2;
                        }
                        if (f8 < floatValue) {
                            c11212g3.m18430b(C11209d.f47657e);
                        }
                        float floatValue3 = ((Number) ((C6429a) c3219g.m5607a()).m11002b()).floatValue();
                        float floatValue4 = ((Number) ((C6429a) c3219g.m5607a()).m11001a()).floatValue();
                        if (floatValue3 > floatValue4) {
                            floatValue3 = floatValue4;
                        }
                        if (f8 > floatValue3) {
                            c11212g3.m18430b(C11209d.f47658f);
                        }
                    }
                }
                if (i28 >= 24) {
                    AbstractC1533D.m3272a(c11212g3, c3228p);
                }
                Object obj31 = c3228p.m5622i().f11622m.get(C3231s.f11661f);
                if (obj31 == null) {
                    obj31 = null;
                }
                C3214b c3214b = (C3214b) obj31;
                if (c3214b != null) {
                    accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(c3214b.f11580a, c3214b.f11581b, false, 0));
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    Object obj32 = c3228p.m5622i().f11622m.get(C3231s.f11660e);
                    if (obj32 == null) {
                        obj32 = null;
                    }
                    if (obj32 != null) {
                        List m5614h2 = C3228p.m5614h(c3228p, 4);
                        int size8 = m5614h2.size();
                        for (int i29 = 0; i29 < size8; i29++) {
                            C3228p c3228p4 = (C3228p) m5614h2.get(i29);
                            if (c3228p4.m5622i().f11622m.containsKey(C3231s.f11649A)) {
                                arrayList3.add(c3228p4);
                            }
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean m7899u = AbstractC4759u.m7899u(arrayList3);
                        accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(m7899u ? 1 : arrayList3.size(), m7899u ? arrayList3.size() : 1, false, 0));
                    }
                }
                AbstractC4759u.m7878V(c11212g3, c3228p);
                C3221i c3221i = (C3221i) AbstractC4759u.m7869K(c3228p.m5624k(), C3231s.f11670o);
                C3213a c3213a9 = (C3213a) AbstractC4759u.m7869K(c3228p.m5624k(), AbstractC3222j.f11599d);
                if (c3221i != null && c3213a9 != null) {
                    Object obj33 = c3228p.m5622i().f11622m.get(C3231s.f11661f);
                    if (obj33 == null) {
                        obj33 = null;
                    }
                    if (obj33 == null) {
                        Object obj34 = c3228p.m5622i().f11622m.get(C3231s.f11660e);
                        if (obj34 == null) {
                            obj34 = null;
                        }
                        if (obj34 == null) {
                            z9 = false;
                            if (!z9) {
                                c11212g3.m18434g("android.widget.HorizontalScrollView");
                            }
                            if (((Number) c3221i.m5608a().mo15a()).floatValue() > 0.0f) {
                                accessibilityNodeInfo2.setScrollable(true);
                            }
                            if (AbstractC1577W.m3483i(c3228p)) {
                                if (C1556L.m3294C(c3221i)) {
                                    c11212g3.m18430b(C11209d.f47657e);
                                    c11212g3.m18430b(!AbstractC1577W.m3484o(c3228p) ? C11209d.f47662j : C11209d.f47660h);
                                }
                                if (C1556L.m3293B(c3221i)) {
                                    c11212g3.m18430b(C11209d.f47658f);
                                    c11212g3.m18430b(!AbstractC1577W.m3484o(c3228p) ? C11209d.f47660h : C11209d.f47662j);
                                }
                            }
                        }
                    }
                    z9 = true;
                    if (!z9) {
                    }
                    if (((Number) c3221i.m5608a().mo15a()).floatValue() > 0.0f) {
                    }
                    if (AbstractC1577W.m3483i(c3228p)) {
                    }
                }
                C3221i c3221i2 = (C3221i) AbstractC4759u.m7869K(c3228p.m5624k(), C3231s.f11671p);
                if (c3221i2 != null && c3213a9 != null) {
                    Object obj35 = c3228p.m5622i().f11622m.get(C3231s.f11661f);
                    if (obj35 == null) {
                        obj35 = null;
                    }
                    if (obj35 == null) {
                        Object obj36 = c3228p.m5622i().f11622m.get(C3231s.f11660e);
                        if (obj36 == null) {
                            obj36 = null;
                        }
                        if (obj36 == null) {
                            z8 = false;
                            if (!z8) {
                                c11212g3.m18434g("android.widget.ScrollView");
                            }
                            if (((Number) c3221i2.m5608a().mo15a()).floatValue() > 0.0f) {
                                accessibilityNodeInfo2.setScrollable(true);
                            }
                            if (AbstractC1577W.m3483i(c3228p)) {
                                if (C1556L.m3294C(c3221i2)) {
                                    c11212g3.m18430b(C11209d.f47657e);
                                    c11212g3.m18430b(C11209d.f47661i);
                                }
                                if (C1556L.m3293B(c3221i2)) {
                                    c11212g3.m18430b(C11209d.f47658f);
                                    c11212g3.m18430b(C11209d.f47659g);
                                }
                            }
                        }
                    }
                    z8 = true;
                    if (!z8) {
                    }
                    if (((Number) c3221i2.m5608a().mo15a()).floatValue() > 0.0f) {
                    }
                    if (AbstractC1577W.m3483i(c3228p)) {
                    }
                }
                if (i28 >= 29) {
                    AbstractC1536E.m3276a(c11212g3, c3228p);
                }
                CharSequence charSequence = (CharSequence) AbstractC4759u.m7869K(c3228p.m5624k(), C3231s.f11659d);
                if (i28 >= 28) {
                    accessibilityNodeInfo2.setPaneTitle(charSequence);
                } else {
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                }
                if (AbstractC1577W.m3483i(c3228p)) {
                    C3213a c3213a10 = (C3213a) AbstractC4759u.m7869K(c3228p.m5624k(), AbstractC3222j.f11613r);
                    if (c3213a10 != null) {
                        c11212g3.m18430b(new C11209d(262144, c3213a10.f11578a));
                    }
                    C3213a c3213a11 = (C3213a) AbstractC4759u.m7869K(c3228p.m5624k(), AbstractC3222j.f11614s);
                    if (c3213a11 != null) {
                        c11212g3.m18430b(new C11209d(524288, c3213a11.f11578a));
                    }
                    C3213a c3213a12 = (C3213a) AbstractC4759u.m7869K(c3228p.m5624k(), AbstractC3222j.f11615t);
                    if (c3213a12 != null) {
                        c11212g3.m18430b(new C11209d(1048576, c3213a12.f11578a));
                    }
                    C3223k m5624k = c3228p.m5624k();
                    C3235w c3235w7 = AbstractC3222j.f11617v;
                    if (m5624k.f11622m.containsKey(c3235w7)) {
                        List list8 = (List) c3228p.m5624k().m5609a(c3235w7);
                        int size9 = list8.size();
                        C10837q c10837q = C1556L.f5457N;
                        if (size9 >= c10837q.f46075b) {
                            throw new IllegalStateException(AbstractC0203L.m514o(new StringBuilder("Can't have more than "), c10837q.f46075b, " custom actions for one widget"));
                        }
                        C10818I c10818i = new C10818I(0);
                        C10843w c10843w2 = AbstractC10813D.f46019a;
                        C10843w c10843w3 = new C10843w();
                        C10818I c10818i2 = c1556l.f5487t;
                        if (c10818i2.f46026m) {
                            AbstractC10819J.m17383a(c10818i2);
                        }
                        if (AbstractC10901a.m17734a(c10818i2.f46029p, i8, c10818i2.f46027n) >= 0) {
                            C10843w c10843w4 = (C10843w) c10818i2.m17378c(i8);
                            C10837q c10837q2 = new C10837q();
                            int[] iArr = c10837q.f46074a;
                            int i30 = 0;
                            for (int i31 = c10837q.f46075b; i30 < i31; i31 = i31) {
                                c10837q2.m17413a(iArr[i30]);
                                i30++;
                            }
                            ArrayList arrayList4 = new ArrayList();
                            int size10 = list8.size();
                            int i32 = 0;
                            while (i32 < size10) {
                                int i33 = size10;
                                C3216d c3216d = (C3216d) list8.get(i32);
                                AbstractC5444k.m9025e(c10843w4);
                                int i34 = i32;
                                if (c10843w4.m17449c(c3216d.m5606a()) >= 0) {
                                    int m17450d = c10843w4.m17450d(c3216d.m5606a());
                                    c10843w = c10843w4;
                                    c10818i.m17380e(m17450d, c3216d.m5606a());
                                    c10843w3.m17453g(m17450d, c3216d.m5606a());
                                    c10837q2.m17416d(m17450d);
                                    c11212g3.m18430b(new C11209d(m17450d, c3216d.m5606a()));
                                } else {
                                    c10843w = c10843w4;
                                    arrayList4.add(c3216d);
                                }
                                i32 = i34 + 1;
                                size10 = i33;
                                c10843w4 = c10843w;
                            }
                            int i35 = 0;
                            for (int size11 = arrayList4.size(); i35 < size11; size11 = size11) {
                                C3216d c3216d2 = (C3216d) arrayList4.get(i35);
                                int m17415c = c10837q2.m17415c(i35);
                                c10818i.m17380e(m17415c, c3216d2.m5606a());
                                c10843w3.m17453g(m17415c, c3216d2.m5606a());
                                c11212g3.m18430b(new C11209d(m17415c, c3216d2.m5606a()));
                                i35++;
                            }
                        } else {
                            int size12 = list8.size();
                            int i36 = 0;
                            while (i36 < size12) {
                                C3216d c3216d3 = (C3216d) list8.get(i36);
                                int m17415c2 = c10837q.m17415c(i36);
                                c10818i.m17380e(m17415c2, c3216d3.m5606a());
                                c10843w3.m17453g(m17415c2, c3216d3.m5606a());
                                c11212g3.m18430b(new C11209d(m17415c2, c3216d3.m5606a()));
                                i36++;
                                list8 = list8;
                            }
                        }
                        c1556l.f5486s.m17380e(i8, c10818i);
                        c10818i2.m17380e(i8, c10843w3);
                    }
                }
                boolean m3324y = c1556l.m3324y(c3228p);
                if (Build.VERSION.SDK_INT >= 28) {
                    accessibilityNodeInfo2.setScreenReaderFocusable(m3324y);
                } else {
                    Bundle extras2 = accessibilityNodeInfo2.getExtras();
                    if (extras2 != null) {
                        extras2.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (m3324y ? 1 : 0) | (extras2.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
                    }
                }
                int m17410e = c1556l.f5460C.m17410e(i8);
                if (m17410e != -1) {
                    AbstractC7080g m3495z2 = AbstractC1577W.m3495z(c1660z.getAndroidViewsHandler$ui_release(), m17410e);
                    if (m3495z2 != null) {
                        accessibilityNodeInfo2.setTraversalBefore(m3495z2);
                    } else {
                        accessibilityNodeInfo2.setTraversalBefore(c1660z, m17410e);
                    }
                    c1556l.m3311j(i8, c11212g3, c1556l.f5462E, null);
                }
                int m17410e2 = c1556l.f5461D.m17410e(i8);
                if (m17410e2 != -1 && (m3495z = AbstractC1577W.m3495z(c1660z.getAndroidViewsHandler$ui_release(), m17410e2)) != null) {
                    accessibilityNodeInfo2.setTraversalAfter(m3495z);
                    c1556l.m3311j(i8, c11212g3, c1556l.f5463F, null);
                }
                c11212g = c11212g3;
                if (c1556l.f5483p && i8 == c1556l.f5481n) {
                    c1556l.f5482o = c11212g;
                }
                return c11212g;
            }
        }
        c11212g = null;
        if (c1556l.f5483p) {
            c1556l.f5482o = c11212g;
        }
        return c11212g;
    }

    @Override // p009B0.C0307x
    /* renamed from: v */
    public final C11212g mo743v() {
        return mo742u(this.f5394o.f5481n);
    }
}
