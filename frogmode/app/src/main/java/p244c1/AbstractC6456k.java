package p244c1;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.media.MediaRoute2Info;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.gms.internal.cast.AbstractC6569A;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.chromium.net.C10375b;
import p004A3.C0145s;
import p008B.AbstractC0200J0;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0194G0;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.C0265x0;
import p017C.AbstractC0400M;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.C1012Z;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p058G5.C1300c;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p072I2.C1726K;
import p100L4.C2792A;
import p100L4.C2880c2;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p150R4.C3889g1;
import p150R4.C3939q1;
import p150R4.C3963v0;
import p150R4.C3968w0;
import p150R4.C3979y1;
import p159S4.AbstractC4069E1;
import p162T.AbstractC4237E3;
import p172U1.C4644B;
import p172U1.C4646C;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p175U4.C4788m;
import p184V4.C5018t1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5089I;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5422z1;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p239b5.C6416u0;
import p244c1.AbstractC6456k;
import p249c7.InterfaceC6563b;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p273f5.C7206H0;
import p273f5.C7210J0;
import p292h6.C7623i;
import p292h6.C7624j;
import p292h6.InterfaceC7622h;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7998V2;
import p300i5.C7800A5;
import p300i5.C8025Y2;
import p300i5.C8107g6;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;
import p302i7.C8382d;
import p307j1.AbstractC8894f;
import p307j1.AbstractC8900l;
import p307j1.AbstractC8902n;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9244b6;
import p320k5.C9254c6;
import p320k5.C9314i6;
import p320k5.C9402s0;
import p320k5.C9405s3;
import p320k5.EnumC9062H4;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.C9779V2;
import p329l5.C9825a3;
import p329l5.C9897i;
import p329l5.C9904i6;
import p329l5.C9906j;
import p329l5.C9942n;
import p349o.AbstractC10303E;
import p350o0.C10334d;
import p358p.C10434b0;
import p378r1.C10747a;
import p394t1.AbstractC10935c0;
import p398t7.AbstractC11138b;
import p408v0.C11428g;
import p411v3.C11465A;
import p411v3.C11469E;
import p411v3.C11512l;
import p411v3.C11533y;
import p411v3.C11534z;
import p414v7.C11580Y;
import p417w1.ActionModeCallbackC11718i;
import p436y3.AbstractC12067B;
import p436y3.C12096h;
import p436y3.C12097i;
import p442z0.AbstractC12295c;

/* renamed from: c1.k */
/* loaded from: classes3.dex */
public abstract class AbstractC6456k {
    /* JADX WARN: Removed duplicated region for block: B:14:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dc  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C12097i m11114C(MediaRoute2Info mediaRoute2Info) {
        String id;
        CharSequence name;
        int connectionState;
        int volumeHandling;
        int volumeMax;
        int volume;
        Bundle extras;
        int i8;
        CharSequence description;
        Uri iconUri;
        Bundle extras2;
        Bundle bundle;
        ArrayList parcelableArrayList;
        if (mediaRoute2Info != null) {
            id = mediaRoute2Info.getId();
            name = mediaRoute2Info.getName();
            C12096h c12096h = new C12096h(id, name.toString());
            connectionState = mediaRoute2Info.getConnectionState();
            Bundle bundle2 = c12096h.f51029a;
            bundle2.putInt("connectionState", connectionState);
            volumeHandling = mediaRoute2Info.getVolumeHandling();
            bundle2.putInt("volumeHandling", volumeHandling);
            volumeMax = mediaRoute2Info.getVolumeMax();
            bundle2.putInt("volumeMax", volumeMax);
            volume = mediaRoute2Info.getVolume();
            bundle2.putInt("volume", volume);
            extras = mediaRoute2Info.getExtras();
            if (extras == null) {
                bundle2.putBundle("extras", null);
            } else {
                bundle2.putBundle("extras", new Bundle(extras));
            }
            bundle2.putBoolean("enabled", true);
            bundle2.putBoolean("canDisconnect", false);
            if (Build.VERSION.SDK_INT >= 34) {
                bundle2.putStringArrayList("deduplicationIds", new ArrayList<>(AbstractC12067B.m19239b(mediaRoute2Info)));
                int m19240c = AbstractC12067B.m19240c(mediaRoute2Info);
                if (m19240c != 2000) {
                    switch (m19240c) {
                        case 1001:
                            i8 = 1;
                            break;
                        case 1002:
                            i8 = 2;
                            break;
                        case 1003:
                            i8 = 4;
                            break;
                        case 1004:
                            i8 = 5;
                            break;
                        case 1005:
                            i8 = 6;
                            break;
                        case 1006:
                            i8 = 7;
                            break;
                        case 1007:
                            i8 = 8;
                            break;
                        case 1008:
                            i8 = 9;
                            break;
                        case 1009:
                            i8 = 10;
                            break;
                    }
                } else {
                    i8 = 1000;
                }
                description = mediaRoute2Info.getDescription();
                if (description != null) {
                    bundle2.putString("status", description.toString());
                }
                iconUri = mediaRoute2Info.getIconUri();
                if (iconUri != null) {
                    bundle2.putString("iconUri", iconUri.toString());
                }
                extras2 = mediaRoute2Info.getExtras();
                if (extras2 != null && extras2.containsKey("androidx.mediarouter.media.KEY_EXTRAS") && extras2.containsKey("androidx.mediarouter.media.KEY_DEVICE_TYPE") && extras2.containsKey("androidx.mediarouter.media.KEY_CONTROL_FILTERS")) {
                    bundle = extras2.getBundle("androidx.mediarouter.media.KEY_EXTRAS");
                    if (bundle != null) {
                        bundle2.putBundle("extras", null);
                    } else {
                        bundle2.putBundle("extras", new Bundle(bundle));
                    }
                    if (i8 == 0) {
                        i8 = extras2.getInt("androidx.mediarouter.media.KEY_DEVICE_TYPE", 0);
                    }
                    bundle2.putInt("deviceType", i8);
                    bundle2.putInt("playbackType", extras2.getInt("androidx.mediarouter.media.KEY_PLAYBACK_TYPE", 1));
                    parcelableArrayList = extras2.getParcelableArrayList("androidx.mediarouter.media.KEY_CONTROL_FILTERS");
                    if (parcelableArrayList != null) {
                        c12096h.m19317a(parcelableArrayList);
                    }
                    return c12096h.m19318b();
                }
            }
            i8 = 0;
            description = mediaRoute2Info.getDescription();
            if (description != null) {
            }
            iconUri = mediaRoute2Info.getIconUri();
            if (iconUri != null) {
            }
            extras2 = mediaRoute2Info.getExtras();
            if (extras2 != null) {
                bundle = extras2.getBundle("androidx.mediarouter.media.KEY_EXTRAS");
                if (bundle != null) {
                }
                if (i8 == 0) {
                }
                bundle2.putInt("deviceType", i8);
                bundle2.putInt("playbackType", extras2.getInt("androidx.mediarouter.media.KEY_PLAYBACK_TYPE", 1));
                parcelableArrayList = extras2.getParcelableArrayList("androidx.mediarouter.media.KEY_CONTROL_FILTERS");
                if (parcelableArrayList != null) {
                }
                return c12096h.m19318b();
            }
        }
        return null;
    }

    /* renamed from: D */
    public static final String m11115D(float f8) {
        if (Float.isNaN(f8)) {
            return "NaN";
        }
        if (Float.isInfinite(f8)) {
            return f8 < 0.0f ? "-Infinity" : "Infinity";
        }
        int max = Math.max(1, 0);
        float pow = (float) Math.pow(10.0f, max);
        float f9 = f8 * pow;
        int i8 = (int) f9;
        if (f9 - i8 >= 0.5f) {
            i8++;
        }
        float f10 = i8 / pow;
        return max > 0 ? String.valueOf(f10) : String.valueOf((int) f10);
    }

    /* renamed from: E */
    public static ActionMode.Callback m11116E(ActionMode.Callback callback) {
        return (!(callback instanceof ActionModeCallbackC11718i) || Build.VERSION.SDK_INT < 26) ? callback : ((ActionModeCallbackC11718i) callback).f49580a;
    }

    /* renamed from: F */
    public static ActionMode.Callback m11117F(ActionMode.Callback callback, TextView textView) {
        int i8 = Build.VERSION.SDK_INT;
        return (i8 < 26 || i8 > 27 || (callback instanceof ActionModeCallbackC11718i) || callback == null) ? callback : new ActionModeCallbackC11718i(callback, textView);
    }

    /* renamed from: G */
    public static int m11118G(int i8, int i9) {
        if (i9 < 0) {
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
        int i10 = i8 + (i8 >> 1) + 1;
        if (i10 < i9) {
            int highestOneBit = Integer.highestOneBit(i9 - 1);
            i10 = highestOneBit + highestOneBit;
        }
        if (i10 < 0) {
            return Integer.MAX_VALUE;
        }
        return i10;
    }

    /* renamed from: a */
    public static final void m11119a(final boolean z8, final float f8, final float f9, final Float f10, final boolean z9, final String str, C6928a c6928a, final C6928a c6928a2, C5155q c5155q, final int i8) {
        Object c9779v2;
        InterfaceC7738q interfaceC7738q;
        final C6928a c6928a3;
        boolean z10;
        boolean z11;
        c5155q.m8509a0(-276887120);
        int i9 = (c5155q.m8524i(c6928a2) ? 8388608 : 4194304) | i8 | (c5155q.m8522h(z8) ? 4 : 2) | (c5155q.m8514d(f8) ? 32 : 16) | (c5155q.m8514d(f9) ? 256 : 128) | (c5155q.m8520g(f10) ? 2048 : 1024) | (c5155q.m8522h(z9) ? 16384 : 8192) | (c5155q.m8520g(str) ? 131072 : 65536);
        if ((4793491 & i9) == 4793490 && c5155q.m8487E()) {
            c5155q.m8500S();
            c6928a3 = c6928a;
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
            c5155q.m8506Y(-1224400529);
            boolean z12 = ((i9 & 14) == 4) | ((i9 & 112) == 32) | ((i9 & 896) == 256) | ((i9 & 7168) == 2048) | ((57344 & i9) == 16384);
            Object m8497O = c5155q.m8497O();
            if (z12 || m8497O == C5145l.f20694a) {
                interfaceC7738q = m10214e;
                c9779v2 = new C9779V2(z8, f8, f9, f10, z9);
                c5155q.m8525i0(c9779v2);
            } else {
                interfaceC7738q = m10214e;
                c9779v2 = m8497O;
            }
            InterfaceC0997J interfaceC0997J = (InterfaceC0997J) c9779v2;
            c5155q.m8536q(false);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, interfaceC7738q);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, interfaceC0997J);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, c7735n);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            c6928a3 = c6928a;
            AbstractC0203L.m521v(6, c5155q, c6928a3, true);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, c7735n);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c3);
            c6928a2.mo3i(c5155q, Integer.valueOf((i9 >> 21) & 14));
            c5155q.m8536q(true);
            c5155q.m8506Y(-1747273394);
            if (f10 == null || AbstractC7049p.m12354c1(str)) {
                z10 = true;
                z11 = false;
            } else {
                z11 = false;
                z10 = true;
                AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n, 12, 6, 22, 0.0f, 8), ((C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a)).f38631l, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, null, AbstractC9820Z7.f41706e, c5155q, (i9 >> 15) & 14, 1575984, 55288);
            }
            c5155q.m8536q(z11);
            c5155q.m8536q(z10);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(z8, f8, f9, f10, z9, str, c6928a3, c6928a2, i8) { // from class: l5.U2

                /* renamed from: m */
                public final /* synthetic */ boolean f41365m;

                /* renamed from: n */
                public final /* synthetic */ float f41366n;

                /* renamed from: o */
                public final /* synthetic */ float f41367o;

                /* renamed from: p */
                public final /* synthetic */ Float f41368p;

                /* renamed from: q */
                public final /* synthetic */ boolean f41369q;

                /* renamed from: r */
                public final /* synthetic */ String f41370r;

                /* renamed from: s */
                public final /* synthetic */ C6928a f41371s;

                /* renamed from: t */
                public final /* synthetic */ C6928a f41372t;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1572865);
                    C6928a c6928a4 = this.f41371s;
                    C6928a c6928a5 = this.f41372t;
                    AbstractC6456k.m11119a(this.f41365m, this.f41366n, this.f41367o, this.f41368p, this.f41369q, this.f41370r, c6928a4, c6928a5, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final void m11120b(C9181U7 c9181u7, C9132P2 c9132p2, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(c9181u7, "session");
        AbstractC5444k.m9028h(c9132p2, "item");
        c5155q.m8509a0(-2072580160);
        int i9 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i8 | (c5155q.m8520g(c9132p2) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), 16, 0.0f, 2);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(8), C7723b.f31611y, c5155q, 6);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10199j);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 6, 0.0f, 0.0f, 13);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(10), C7723b.f31609w, c5155q, 54);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10201l);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            C11428g m9601u = AbstractC5779a.m9601u();
            c5155q.m8506Y(5004770);
            boolean z8 = (i9 & 14) == 4;
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                m8497O = new C9897i(10, c9181u7);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15954p(m9601u, "Back", (InterfaceC5040a) m8497O, null, 0L, c5155q, 48, 24);
            EnumC9062H4 enumC9062H4 = c9181u7.f38639a;
            AbstractC6569A.m11662m(enumC9062H4, null, c5155q, 0);
            c5155q.m8506Y(1106739221);
            if (enumC9062H4 == EnumC9062H4.f37939t || enumC9062H4 == EnumC9062H4.f37940u) {
                AbstractC9778V1.m15953o(c9132p2, null, c5155q, (i9 >> 3) & 14, 2);
            }
            c5155q.m8536q(false);
            c5155q.m8536q(true);
            m11122d(c9132p2, null, null, false, false, null, AbstractC6929b.m12224b(151156085, new C3979y1(c9132p2, 22, c9180u6), c5155q), c5155q, ((i9 >> 3) & 14) | 1572864, 62);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9942n(c9181u7, c9132p2, i8, 6);
        }
    }

    /* renamed from: c */
    public static final void m11121c(final String str, final String str2, final long j8, final long j9, final boolean z8, final boolean z9, final boolean z10, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC5040a interfaceC5040a3, final InterfaceC5040a interfaceC5040a4, final InterfaceC5040a interfaceC5040a5, final InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a6, final InterfaceC5040a interfaceC5040a7, final List list, final InterfaceC5040a interfaceC5040a8, final InterfaceC5040a interfaceC5040a9, final boolean z11, final InterfaceC5040a interfaceC5040a10, final InterfaceC5040a interfaceC5040a11, final InterfaceC5040a interfaceC5040a12, final InterfaceC5042c interfaceC5042c2, final C8025Y2 c8025y2, final boolean z12, C7735n c7735n, C5155q c5155q, final int i8) {
        final C7735n c7735n2;
        AbstractC5444k.m9028h(interfaceC5040a, "onPrevious");
        AbstractC5444k.m9028h(interfaceC5040a2, "onRewind");
        AbstractC5444k.m9028h(interfaceC5040a3, "onPlayPause");
        AbstractC5444k.m9028h(interfaceC5040a4, "onForward");
        AbstractC5444k.m9028h(interfaceC5040a5, "onNext");
        AbstractC5444k.m9028h(interfaceC5042c, "onSeek");
        AbstractC5444k.m9028h(interfaceC5040a6, "onCaptions");
        AbstractC5444k.m9028h(interfaceC5040a7, "onSettings");
        c5155q.m8509a0(534451333);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2) | (c5155q.m8520g(str2) ? 32 : 16) | (c5155q.m8518f(j8) ? 256 : 128) | (c5155q.m8518f(j9) ? 2048 : 1024) | (c5155q.m8522h(z8) ? 16384 : 8192) | (c5155q.m8522h(z9) ? 131072 : 65536) | (c5155q.m8522h(z10) ? 1048576 : 524288) | (c5155q.m8524i(interfaceC5040a) ? 8388608 : 4194304) | (c5155q.m8524i(interfaceC5040a2) ? 67108864 : 33554432) | (c5155q.m8524i(interfaceC5040a3) ? 536870912 : 268435456);
        int i10 = (c5155q.m8524i(interfaceC5040a4) ? 4 : 2) | (c5155q.m8524i(interfaceC5040a5) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a6) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5040a7) ? 16384 : 8192) | (c5155q.m8524i(list) ? 131072 : 65536) | (c5155q.m8524i(interfaceC5040a8) ? 1048576 : 524288) | (c5155q.m8524i(interfaceC5040a9) ? 8388608 : 4194304) | (c5155q.m8522h(z11) ? 67108864 : 33554432) | (c5155q.m8524i(interfaceC5040a10) ? 536870912 : 268435456);
        int i11 = 390 | (c5155q.m8524i(interfaceC5040a12) ? 32 : 16) | (c5155q.m8520g(c8025y2) ? 2048 : 1024) | (c5155q.m8522h(z12) ? 16384 : 8192) | 196608;
        if ((i9 & 306783379) == 306783378 && (i10 & 306783379) == 306783378 && (i11 & 74899) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            int i12 = i9 << 3;
            int i13 = (i9 & 126) | ((i9 >> 6) & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 3670016) | (29360128 & i12) | (i12 & 234881024) | (i12 & 1879048192);
            int i14 = i10 << 3;
            AbstractC7998V2.m13689k(str, str2, z8, j8, j9, 0L, z9, z10, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, interfaceC5040a5, interfaceC5042c, c7735n3, interfaceC5040a12, list, interfaceC5042c2, z11, c8025y2, z12, false, AbstractC6929b.m12224b(-1379699685, new C5422z1(interfaceC5040a8, interfaceC5040a12, 1), c5155q), AbstractC6929b.m12224b(117746426, new C3963v0(12, interfaceC5040a11), c5155q), AbstractC6929b.m12224b(1615192537, new C5018t1(interfaceC5040a9, interfaceC5040a6, interfaceC5040a12, interfaceC5040a7, interfaceC5040a10, z11), c5155q), c5155q, i13, ((i9 >> 27) & 14) | (i14 & 112) | (i14 & 896) | (i14 & 7168) | 24576 | ((i11 << 12) & 458752) | (i14 & 3670016) | 12582912 | (i10 & 234881024) | ((i11 << 18) & 1879048192), ((i11 >> 12) & 14) | 28032, 2097184);
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(str, str2, j8, j9, z8, z9, z10, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, interfaceC5040a5, interfaceC5042c, interfaceC5040a6, interfaceC5040a7, list, interfaceC5040a8, interfaceC5040a9, z11, interfaceC5040a10, interfaceC5040a11, interfaceC5040a12, interfaceC5042c2, c8025y2, z12, c7735n2, i8) { // from class: i5.e0

                /* renamed from: A */
                public final /* synthetic */ InterfaceC5040a f34157A;

                /* renamed from: B */
                public final /* synthetic */ List f34158B;

                /* renamed from: C */
                public final /* synthetic */ InterfaceC5040a f34159C;

                /* renamed from: D */
                public final /* synthetic */ InterfaceC5040a f34160D;

                /* renamed from: E */
                public final /* synthetic */ boolean f34161E;

                /* renamed from: F */
                public final /* synthetic */ InterfaceC5040a f34162F;

                /* renamed from: G */
                public final /* synthetic */ InterfaceC5040a f34163G;

                /* renamed from: H */
                public final /* synthetic */ InterfaceC5040a f34164H;

                /* renamed from: I */
                public final /* synthetic */ InterfaceC5042c f34165I;

                /* renamed from: J */
                public final /* synthetic */ C8025Y2 f34166J;

                /* renamed from: K */
                public final /* synthetic */ boolean f34167K;

                /* renamed from: L */
                public final /* synthetic */ C7735n f34168L;

                /* renamed from: m */
                public final /* synthetic */ String f34169m;

                /* renamed from: n */
                public final /* synthetic */ String f34170n;

                /* renamed from: o */
                public final /* synthetic */ long f34171o;

                /* renamed from: p */
                public final /* synthetic */ long f34172p;

                /* renamed from: q */
                public final /* synthetic */ boolean f34173q;

                /* renamed from: r */
                public final /* synthetic */ boolean f34174r;

                /* renamed from: s */
                public final /* synthetic */ boolean f34175s;

                /* renamed from: t */
                public final /* synthetic */ InterfaceC5040a f34176t;

                /* renamed from: u */
                public final /* synthetic */ InterfaceC5040a f34177u;

                /* renamed from: v */
                public final /* synthetic */ InterfaceC5040a f34178v;

                /* renamed from: w */
                public final /* synthetic */ InterfaceC5040a f34179w;

                /* renamed from: x */
                public final /* synthetic */ InterfaceC5040a f34180x;

                /* renamed from: y */
                public final /* synthetic */ InterfaceC5042c f34181y;

                /* renamed from: z */
                public final /* synthetic */ InterfaceC5040a f34182z;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    boolean z13 = this.f34167K;
                    C7735n c7735n4 = this.f34168L;
                    AbstractC6456k.m11121c(this.f34169m, this.f34170n, this.f34171o, this.f34172p, this.f34173q, this.f34174r, this.f34175s, this.f34176t, this.f34177u, this.f34178v, this.f34179w, this.f34180x, this.f34181y, this.f34182z, this.f34157A, this.f34158B, this.f34159C, this.f34160D, this.f34161E, this.f34162F, this.f34163G, this.f34164H, this.f34165I, this.f34166J, z13, c7735n4, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0045  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11122d(C9132P2 c9132p2, Boolean bool, String str, boolean z8, boolean z9, InterfaceC5042c interfaceC5042c, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        int i10;
        Boolean bool2;
        int i11;
        String str2;
        int i12;
        boolean z10;
        int i13;
        boolean z11;
        int i14;
        InterfaceC5042c interfaceC5042c2;
        C6928a c6928a2;
        Boolean bool3;
        String str3;
        boolean z12;
        InterfaceC5042c interfaceC5042c3;
        boolean z13;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(c9132p2, "item");
        c5155q.m8509a0(-188900653);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(c9132p2) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        int i15 = i9 & 2;
        if (i15 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            bool2 = bool;
            i10 |= c5155q.m8520g(bool2) ? 32 : 16;
            i11 = i9 & 4;
            if (i11 == 0) {
                i10 |= 384;
            } else if ((i8 & 384) == 0) {
                str2 = str;
                i10 |= c5155q.m8520g(str2) ? 256 : 128;
                i12 = i9 & 8;
                if (i12 != 0) {
                    i10 |= 3072;
                } else if ((i8 & 3072) == 0) {
                    z10 = z8;
                    i10 |= c5155q.m8522h(z10) ? 2048 : 1024;
                    i13 = i9 & 16;
                    if (i13 == 0) {
                        i10 |= 24576;
                    } else if ((i8 & 24576) == 0) {
                        z11 = z9;
                        i10 |= c5155q.m8522h(z11) ? 16384 : 8192;
                        i14 = i9 & 32;
                        if (i14 != 0) {
                            i10 |= 196608;
                        } else if ((196608 & i8) == 0) {
                            interfaceC5042c2 = interfaceC5042c;
                            i10 |= c5155q.m8524i(interfaceC5042c2) ? 131072 : 65536;
                            if ((1572864 & i8) != 0) {
                                c6928a2 = c6928a;
                                i10 |= c5155q.m8524i(c6928a2) ? 1048576 : 524288;
                            } else {
                                c6928a2 = c6928a;
                            }
                            if ((i10 & 599187) == 599186 || !c5155q.m8487E()) {
                                if (i15 != 0) {
                                    bool2 = null;
                                }
                                String str4 = i11 == 0 ? null : str2;
                                if (i12 != 0) {
                                    z10 = false;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if (i14 != 0) {
                                    c5155q.m8506Y(1849434622);
                                    Object m8497O = c5155q.m8497O();
                                    if (m8497O == C5145l.f20694a) {
                                        m8497O = new C9906j(16);
                                        c5155q.m8525i0(m8497O);
                                    }
                                    c5155q.m8536q(false);
                                    interfaceC5042c2 = (InterfaceC5042c) m8497O;
                                }
                                Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                                C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
                                boolean z14 = c5155q.m8530l(AbstractC9778V1.f41424b) == EnumC9062H4.f37941v;
                                boolean z15 = !((C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c)).m15637g();
                                InterfaceC7738q m10214e = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
                                Boolean bool4 = bool2;
                                boolean z16 = z10;
                                InterfaceC5042c interfaceC5042c4 = interfaceC5042c2;
                                boolean z17 = z11;
                                C9825a3 c9825a3 = new C9825a3(bool4, str4, c9132p2, z14, context, z15, interfaceC5042c4, z16, c6928a2, c9180u6, z17);
                                String str5 = str4;
                                AbstractC12295c.m19524a(m10214e, null, false, AbstractC6929b.m12224b(-2093265495, c9825a3, c5155q), c5155q, 3078, 6);
                                bool3 = bool4;
                                str3 = str5;
                                z12 = z16;
                                interfaceC5042c3 = interfaceC5042c4;
                                z13 = z17;
                            } else {
                                c5155q.m8500S();
                                bool3 = bool2;
                                str3 = str2;
                                z12 = z10;
                                z13 = z11;
                                interfaceC5042c3 = interfaceC5042c2;
                            }
                            m8541v = c5155q.m8541v();
                            if (m8541v == null) {
                                m8541v.f20721d = new C8107g6(c9132p2, bool3, str3, z12, z13, interfaceC5042c3, c6928a, i8, i9);
                                return;
                            }
                            return;
                        }
                        interfaceC5042c2 = interfaceC5042c;
                        if ((1572864 & i8) != 0) {
                        }
                        if ((i10 & 599187) == 599186) {
                        }
                        if (i15 != 0) {
                        }
                        if (i11 == 0) {
                        }
                        if (i12 != 0) {
                        }
                        if (i13 != 0) {
                        }
                        if (i14 != 0) {
                        }
                        Context context2 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                        C9180U6 c9180u62 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
                        if (c5155q.m8530l(AbstractC9778V1.f41424b) == EnumC9062H4.f37941v) {
                        }
                        boolean z152 = !((C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c)).m15637g();
                        InterfaceC7738q m10214e2 = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
                        Boolean bool42 = bool2;
                        boolean z162 = z10;
                        InterfaceC5042c interfaceC5042c42 = interfaceC5042c2;
                        boolean z172 = z11;
                        C9825a3 c9825a32 = new C9825a3(bool42, str4, c9132p2, z14, context2, z152, interfaceC5042c42, z162, c6928a2, c9180u62, z172);
                        String str52 = str4;
                        AbstractC12295c.m19524a(m10214e2, null, false, AbstractC6929b.m12224b(-2093265495, c9825a32, c5155q), c5155q, 3078, 6);
                        bool3 = bool42;
                        str3 = str52;
                        z12 = z162;
                        interfaceC5042c3 = interfaceC5042c42;
                        z13 = z172;
                        m8541v = c5155q.m8541v();
                        if (m8541v == null) {
                        }
                    }
                    z11 = z9;
                    i14 = i9 & 32;
                    if (i14 != 0) {
                    }
                    interfaceC5042c2 = interfaceC5042c;
                    if ((1572864 & i8) != 0) {
                    }
                    if ((i10 & 599187) == 599186) {
                    }
                    if (i15 != 0) {
                    }
                    if (i11 == 0) {
                    }
                    if (i12 != 0) {
                    }
                    if (i13 != 0) {
                    }
                    if (i14 != 0) {
                    }
                    Context context22 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                    C9180U6 c9180u622 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
                    if (c5155q.m8530l(AbstractC9778V1.f41424b) == EnumC9062H4.f37941v) {
                    }
                    boolean z1522 = !((C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c)).m15637g();
                    InterfaceC7738q m10214e22 = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
                    Boolean bool422 = bool2;
                    boolean z1622 = z10;
                    InterfaceC5042c interfaceC5042c422 = interfaceC5042c2;
                    boolean z1722 = z11;
                    C9825a3 c9825a322 = new C9825a3(bool422, str4, c9132p2, z14, context22, z1522, interfaceC5042c422, z1622, c6928a2, c9180u622, z1722);
                    String str522 = str4;
                    AbstractC12295c.m19524a(m10214e22, null, false, AbstractC6929b.m12224b(-2093265495, c9825a322, c5155q), c5155q, 3078, 6);
                    bool3 = bool422;
                    str3 = str522;
                    z12 = z1622;
                    interfaceC5042c3 = interfaceC5042c422;
                    z13 = z1722;
                    m8541v = c5155q.m8541v();
                    if (m8541v == null) {
                    }
                }
                z10 = z8;
                i13 = i9 & 16;
                if (i13 == 0) {
                }
                z11 = z9;
                i14 = i9 & 32;
                if (i14 != 0) {
                }
                interfaceC5042c2 = interfaceC5042c;
                if ((1572864 & i8) != 0) {
                }
                if ((i10 & 599187) == 599186) {
                }
                if (i15 != 0) {
                }
                if (i11 == 0) {
                }
                if (i12 != 0) {
                }
                if (i13 != 0) {
                }
                if (i14 != 0) {
                }
                Context context222 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                C9180U6 c9180u6222 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
                if (c5155q.m8530l(AbstractC9778V1.f41424b) == EnumC9062H4.f37941v) {
                }
                boolean z15222 = !((C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c)).m15637g();
                InterfaceC7738q m10214e222 = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
                Boolean bool4222 = bool2;
                boolean z16222 = z10;
                InterfaceC5042c interfaceC5042c4222 = interfaceC5042c2;
                boolean z17222 = z11;
                C9825a3 c9825a3222 = new C9825a3(bool4222, str4, c9132p2, z14, context222, z15222, interfaceC5042c4222, z16222, c6928a2, c9180u6222, z17222);
                String str5222 = str4;
                AbstractC12295c.m19524a(m10214e222, null, false, AbstractC6929b.m12224b(-2093265495, c9825a3222, c5155q), c5155q, 3078, 6);
                bool3 = bool4222;
                str3 = str5222;
                z12 = z16222;
                interfaceC5042c3 = interfaceC5042c4222;
                z13 = z17222;
                m8541v = c5155q.m8541v();
                if (m8541v == null) {
                }
            }
            str2 = str;
            i12 = i9 & 8;
            if (i12 != 0) {
            }
            z10 = z8;
            i13 = i9 & 16;
            if (i13 == 0) {
            }
            z11 = z9;
            i14 = i9 & 32;
            if (i14 != 0) {
            }
            interfaceC5042c2 = interfaceC5042c;
            if ((1572864 & i8) != 0) {
            }
            if ((i10 & 599187) == 599186) {
            }
            if (i15 != 0) {
            }
            if (i11 == 0) {
            }
            if (i12 != 0) {
            }
            if (i13 != 0) {
            }
            if (i14 != 0) {
            }
            Context context2222 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            C9180U6 c9180u62222 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            if (c5155q.m8530l(AbstractC9778V1.f41424b) == EnumC9062H4.f37941v) {
            }
            boolean z152222 = !((C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c)).m15637g();
            InterfaceC7738q m10214e2222 = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
            Boolean bool42222 = bool2;
            boolean z162222 = z10;
            InterfaceC5042c interfaceC5042c42222 = interfaceC5042c2;
            boolean z172222 = z11;
            C9825a3 c9825a32222 = new C9825a3(bool42222, str4, c9132p2, z14, context2222, z152222, interfaceC5042c42222, z162222, c6928a2, c9180u62222, z172222);
            String str52222 = str4;
            AbstractC12295c.m19524a(m10214e2222, null, false, AbstractC6929b.m12224b(-2093265495, c9825a32222, c5155q), c5155q, 3078, 6);
            bool3 = bool42222;
            str3 = str52222;
            z12 = z162222;
            interfaceC5042c3 = interfaceC5042c42222;
            z13 = z172222;
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
            }
        }
        bool2 = bool;
        i11 = i9 & 4;
        if (i11 == 0) {
        }
        str2 = str;
        i12 = i9 & 8;
        if (i12 != 0) {
        }
        z10 = z8;
        i13 = i9 & 16;
        if (i13 == 0) {
        }
        z11 = z9;
        i14 = i9 & 32;
        if (i14 != 0) {
        }
        interfaceC5042c2 = interfaceC5042c;
        if ((1572864 & i8) != 0) {
        }
        if ((i10 & 599187) == 599186) {
        }
        if (i15 != 0) {
        }
        if (i11 == 0) {
        }
        if (i12 != 0) {
        }
        if (i13 != 0) {
        }
        if (i14 != 0) {
        }
        Context context22222 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        C9180U6 c9180u622222 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
        if (c5155q.m8530l(AbstractC9778V1.f41424b) == EnumC9062H4.f37941v) {
        }
        boolean z1522222 = !((C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c)).m15637g();
        InterfaceC7738q m10214e22222 = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
        Boolean bool422222 = bool2;
        boolean z1622222 = z10;
        InterfaceC5042c interfaceC5042c422222 = interfaceC5042c2;
        boolean z1722222 = z11;
        C9825a3 c9825a322222 = new C9825a3(bool422222, str4, c9132p2, z14, context22222, z1522222, interfaceC5042c422222, z1622222, c6928a2, c9180u622222, z1722222);
        String str522222 = str4;
        AbstractC12295c.m19524a(m10214e22222, null, false, AbstractC6929b.m12224b(-2093265495, c9825a322222, c5155q), c5155q, 3078, 6);
        bool3 = bool422222;
        str3 = str522222;
        z12 = z1622222;
        interfaceC5042c3 = interfaceC5042c422222;
        z13 = z1722222;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: e */
    public static final void m11123e(final C9181U7 c9181u7, final C9132P2 c9132p2, C5155q c5155q, int i8) {
        int i9;
        C5130d0 c5130d0;
        boolean z8;
        Integer num;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        C9180U6 c9180u6;
        InterfaceC5122Z interfaceC5122Z3;
        C5155q c5155q2;
        final InterfaceC5122Z interfaceC5122Z4;
        final InterfaceC5122Z interfaceC5122Z5;
        final InterfaceC5122Z interfaceC5122Z6;
        C9181U7 c9181u72;
        C9132P2 c9132p22;
        C9254c6 c9254c6;
        C5155q c5155q3 = c5155q;
        AbstractC5444k.m9028h(c9181u7, "session");
        c5155q3.m8509a0(1410543348);
        int i10 = 2;
        if ((i8 & 6) == 0) {
            i9 = i8 | (c5155q3.m8520g(c9181u7) ? 4 : 2);
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q3.m8520g(c9132p2) ? 32 : 16;
        }
        int i11 = i9;
        if ((i11 & 19) == 18 && c5155q3.m8487E()) {
            c5155q3.m8500S();
            c9181u72 = c9181u7;
            c9132p22 = c9132p2;
        } else {
            C9180U6 c9180u62 = (C9180U6) c5155q3.m8530l(AbstractC9778V1.f41423a);
            boolean m9023c = AbstractC5444k.m9023c(c9132p2.f38354e, "ARTIST");
            final int m6301E = AbstractC3487a.m6301E(((Configuration) c5155q3.m8530l(AndroidCompositionLocals_androidKt.f24547a)).screenWidthDp / 155, 2, 6);
            int i12 = c9132p2.f38350a;
            Object[] objArr = {Integer.valueOf(i12)};
            c5155q3.m8506Y(5004770);
            boolean m8522h = c5155q3.m8522h(m9023c);
            Object m8497O = c5155q3.m8497O();
            Object obj = C5145l.f20694a;
            if (m8522h || m8497O == obj) {
                m8497O = new C6416u0(i10, m9023c);
                c5155q3.m8525i0(m8497O);
            }
            c5155q3.m8536q(false);
            InterfaceC5122Z interfaceC5122Z7 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O, c5155q3, 0, 6);
            c5155q3.m8504W(-1677486199, c5155q3.m8489G(Integer.valueOf(i12), Boolean.valueOf(((Boolean) interfaceC5122Z7.getValue()).booleanValue())));
            c5155q3.m8506Y(1849434622);
            Object m8497O2 = c5155q3.m8497O();
            String str = c9132p2.f38365p;
            if (m8497O2 == obj) {
                if (((Boolean) interfaceC5122Z7.getValue()).booleanValue() && (c9254c6 = (C9254c6) C9314i6.f39247c.m17402b(str)) != null) {
                    if (SystemClock.elapsedRealtime() - c9254c6.f39009a >= 600000) {
                        c9254c6 = null;
                    }
                    if (c9254c6 != null) {
                        m8497O2 = c9254c6.f39010b;
                        c5155q3.m8525i0(m8497O2);
                    }
                }
                m8497O2 = null;
                c5155q3.m8525i0(m8497O2);
            }
            List list = (List) m8497O2;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q3, false);
            C5112U c5112u = C5112U.f20651r;
            if (m507h == obj) {
                m507h = AbstractC5157r.m8564S(list == null ? C1157z.f3959m : list, c5112u);
                c5155q3.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z8 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q3, false);
            if (m507h2 == obj) {
                m507h2 = AbstractC5157r.m8564S(list == null ? 0 : null, c5112u);
                c5155q3.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z9 = (InterfaceC5122Z) m507h2;
            Object m507h3 = AbstractC0203L.m507h(1849434622, c5155q3, false);
            if (m507h3 == obj) {
                m507h3 = AbstractC5157r.m8564S(list != null ? Integer.valueOf(list.size()) : null, c5112u);
                c5155q3.m8525i0(m507h3);
            }
            InterfaceC5122Z interfaceC5122Z10 = (InterfaceC5122Z) m507h3;
            Object m507h4 = AbstractC0203L.m507h(1849434622, c5155q3, false);
            if (m507h4 == obj) {
                m507h4 = AbstractC5157r.m8562Q(0);
                c5155q3.m8525i0(m507h4);
            }
            C5130d0 c5130d02 = (C5130d0) m507h4;
            Object m507h5 = AbstractC0203L.m507h(1849434622, c5155q3, false);
            if (m507h5 == obj) {
                m507h5 = AbstractC5157r.m8564S(Boolean.valueOf(list == null), c5112u);
                c5155q3.m8525i0(m507h5);
            }
            final InterfaceC5122Z interfaceC5122Z11 = (InterfaceC5122Z) m507h5;
            Object m507h6 = AbstractC0203L.m507h(1849434622, c5155q3, false);
            if (m507h6 == obj) {
                m507h6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q3.m8525i0(m507h6);
            }
            InterfaceC5122Z interfaceC5122Z12 = (InterfaceC5122Z) m507h6;
            c5155q3.m8536q(false);
            C0396I m974a = AbstractC0400M.m974a(0, 3, c5155q3);
            Object[] objArr2 = new Object[0];
            c5155q3.m8506Y(1849434622);
            Object m8497O3 = c5155q3.m8497O();
            if (m8497O3 == obj) {
                m8497O3 = new C9405s3(26);
                c5155q3.m8525i0(m8497O3);
            }
            c5155q3.m8536q(false);
            InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr2, null, (InterfaceC5040a) m8497O3, c5155q3, 3072, 6);
            c5155q3.m8506Y(1849434622);
            Object m8497O4 = c5155q3.m8497O();
            if (m8497O4 == obj) {
                if (m9023c && !((Boolean) interfaceC5122Z7.getValue()).booleanValue()) {
                    C9314i6 c9314i6 = C9314i6.f39245a;
                    if (C9314i6.m15527e(c9132p2) != null || AbstractC7056w.m12391I0(str, "ytmusic:artist:", false)) {
                        m8497O4 = new C9244b6(c9132p2);
                        c5155q3.m8525i0(m8497O4);
                    }
                }
                m8497O4 = null;
                c5155q3.m8525i0(m8497O4);
            }
            C9244b6 c9244b6 = (C9244b6) m8497O4;
            c5155q3.m8536q(false);
            Integer m7229o = AbstractC4069E1.m7229o(c5130d02, c5155q3, -1224400529);
            int i13 = i11 & 112;
            boolean m8524i = c5155q3.m8524i(c9244b6) | (i13 == 32) | c5155q3.m8520g(interfaceC5122Z7) | c5155q3.m8522h(m9023c);
            Object m8497O5 = c5155q3.m8497O();
            if (m8524i || m8497O5 == obj) {
                c5130d0 = c5130d02;
                z8 = m9023c;
                num = m7229o;
                interfaceC5122Z = interfaceC5122Z13;
                interfaceC5122Z2 = interfaceC5122Z12;
                c9180u6 = c9180u62;
                interfaceC5122Z3 = interfaceC5122Z10;
                c5155q2 = c5155q3;
                m8497O5 = new C9904i6(c9244b6, c9132p2, z8, interfaceC5122Z9, interfaceC5122Z11, interfaceC5122Z2, interfaceC5122Z7, interfaceC5122Z8, interfaceC5122Z3, null);
                interfaceC5122Z4 = interfaceC5122Z9;
                interfaceC5122Z5 = interfaceC5122Z7;
                interfaceC5122Z6 = interfaceC5122Z8;
                c5155q2.m8525i0(m8497O5);
            } else {
                c5130d0 = c5130d02;
                num = m7229o;
                interfaceC5122Z = interfaceC5122Z13;
                interfaceC5122Z2 = interfaceC5122Z12;
                interfaceC5122Z6 = interfaceC5122Z8;
                c9180u6 = c9180u62;
                z8 = m9023c;
                interfaceC5122Z5 = interfaceC5122Z7;
                interfaceC5122Z4 = interfaceC5122Z9;
                interfaceC5122Z3 = interfaceC5122Z10;
                c5155q2 = c5155q3;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O5, c5155q2, num);
            FillElement fillElement = AbstractC6079e.f24408c;
            WeakHashMap weakHashMap = C0194G0.f664w;
            InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, C0222c.m557f(c5155q2).f675k);
            C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 28, 7);
            C0230g m577h = AbstractC0240l.m577h(8);
            c5155q2.m8506Y(-1224400529);
            final C9180U6 c9180u63 = c9180u6;
            final InterfaceC5122Z interfaceC5122Z14 = interfaceC5122Z;
            boolean m8522h2 = ((i11 & 14) == 4) | (i13 == 32) | c5155q2.m8522h(z8) | c5155q2.m8520g(c9180u63) | c5155q2.m8520g(interfaceC5122Z5) | c5155q2.m8520g(interfaceC5122Z14) | c5155q2.m8516e(m6301E);
            Object m8497O6 = c5155q2.m8497O();
            if (m8522h2 || m8497O6 == obj) {
                final InterfaceC5122Z interfaceC5122Z15 = interfaceC5122Z2;
                final boolean z9 = z8;
                final InterfaceC5122Z interfaceC5122Z16 = interfaceC5122Z3;
                final C5130d0 c5130d03 = c5130d0;
                InterfaceC5042c interfaceC5042c = new InterfaceC5042c() { // from class: l5.g6
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code restructure failed: missing block: B:29:0x0108, code lost:
                    
                        if (r5.equals("compile") == false) goto L44;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:30:0x0134, code lost:
                    
                        r5 = "Compilations";
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:41:0x011c, code lost:
                    
                        if (r5.equals("ep") == false) goto L44;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:42:0x0128, code lost:
                    
                        r5 = "Singles & EPs";
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:44:0x0125, code lost:
                    
                        if (r5.equals("single") == false) goto L44;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:46:0x0130, code lost:
                    
                        if (r5.equals("compilation") == false) goto L44;
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r13v2 */
                    /* JADX WARN: Type inference failed for: r13v9, types: [java.util.ArrayList] */
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object mo350c(Object obj2) {
                        ?? r13;
                        InterfaceC5122Z interfaceC5122Z17;
                        C9132P2 c9132p23;
                        Map map;
                        InterfaceC5122Z interfaceC5122Z18;
                        InterfaceC5122Z interfaceC5122Z19;
                        String str2;
                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj2;
                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                        C9132P2 c9132p24 = c9132p2;
                        InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z5;
                        C9181U7 c9181u73 = c9181u7;
                        boolean z10 = z9;
                        C9180U6 c9180u64 = c9180u63;
                        InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z16;
                        InterfaceC5122Z interfaceC5122Z22 = interfaceC5122Z6;
                        InterfaceC5122Z interfaceC5122Z23 = interfaceC5122Z20;
                        InterfaceC5122Z interfaceC5122Z24 = interfaceC5122Z22;
                        AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C9913j6(c9181u73, c9132p24, z10, c9180u64, interfaceC5122Z21, interfaceC5122Z20, interfaceC5122Z22), true, 713500021), 3);
                        boolean booleanValue = ((Boolean) interfaceC5122Z23.getValue()).booleanValue();
                        InterfaceC5122Z interfaceC5122Z25 = interfaceC5122Z14;
                        if (booleanValue && (((List) interfaceC5122Z24.getValue()).size() > 5 || ((String) interfaceC5122Z25.getValue()).length() > 0)) {
                            AbstractC0203L.m501b(interfaceC0425y, "find", new C6928a(new C7206H0(13, interfaceC5122Z25), true, 702014160), 2);
                        }
                        if (((Boolean) interfaceC5122Z23.getValue()).booleanValue()) {
                            List list2 = (List) interfaceC5122Z24.getValue();
                            r13 = new ArrayList();
                            for (Object obj3 : list2) {
                                if (AbstractC7049p.m12340O0(((C9132P2) obj3).f38352c, AbstractC7049p.m12333E1((String) interfaceC5122Z25.getValue()).toString(), true)) {
                                    r13.add(obj3);
                                }
                            }
                        } else {
                            r13 = (List) interfaceC5122Z24.getValue();
                        }
                        List list3 = r13;
                        if (((Boolean) interfaceC5122Z23.getValue()).booleanValue()) {
                            C9314i6 c9314i62 = C9314i6.f39245a;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator it = list3.iterator();
                            while (it.hasNext()) {
                                InterfaceC5122Z interfaceC5122Z26 = interfaceC5122Z23;
                                Object next = it.next();
                                Iterator it2 = it;
                                C9132P2 c9132p25 = (C9132P2) next;
                                C9132P2 c9132p26 = c9132p24;
                                AbstractC5444k.m9028h(c9132p25, "item");
                                String str3 = c9132p25.f38372w;
                                switch (str3.hashCode()) {
                                    case -2076770877:
                                        break;
                                    case -902265784:
                                        break;
                                    case 3243:
                                        break;
                                    case 92896879:
                                        if (str3.equals("album")) {
                                            str2 = "Albums";
                                            break;
                                        }
                                        str2 = "Other releases";
                                        break;
                                    case 950491699:
                                        break;
                                    default:
                                        str2 = "Other releases";
                                        break;
                                }
                                Object obj4 = linkedHashMap.get(str2);
                                if (obj4 == null) {
                                    obj4 = AbstractC5147m.m8453x(str2, linkedHashMap);
                                }
                                ((List) obj4).add(next);
                                interfaceC5122Z23 = interfaceC5122Z26;
                                it = it2;
                                c9132p24 = c9132p26;
                            }
                            interfaceC5122Z17 = interfaceC5122Z23;
                            c9132p23 = c9132p24;
                            map = linkedHashMap;
                        } else {
                            interfaceC5122Z17 = interfaceC5122Z23;
                            c9132p23 = c9132p24;
                            map = AbstractC1125G.m2225d0(new C0911j("", list3));
                        }
                        Map map2 = map;
                        for (String str4 : ((Boolean) interfaceC5122Z17.getValue()).booleanValue() ? AbstractC1148q.m2345h0("Albums", "Singles & EPs", "Compilations", "Other releases") : AbstractC4759u.m7871M("")) {
                            List list4 = (List) map2.get(str4);
                            if (list4 == null) {
                                list4 = C1157z.f3959m;
                            }
                            List list5 = list4;
                            if (!list5.isEmpty()) {
                                if (((Boolean) interfaceC5122Z17.getValue()).booleanValue()) {
                                    AbstractC0203L.m501b(interfaceC0425y, str4, new C6928a(new C3968w0(str4, 23), true, 1141987433), 2);
                                    int i14 = m6301E;
                                    ArrayList m2293E0 = AbstractC1147p.m2293E0(list5, i14);
                                    interfaceC5122Z18 = interfaceC5122Z24;
                                    interfaceC5122Z19 = interfaceC5122Z25;
                                    interfaceC0425y.mo988c(m2293E0.size(), new C8382d(new C9615D(str4, 3), 28, m2293E0), new C1012Z(28, m2293E0, false), new C6928a(new C7210J0(m2293E0, i14, c9181u73, c9180u64, 4), true, -632812321));
                                } else {
                                    interfaceC5122Z18 = interfaceC5122Z24;
                                    interfaceC5122Z19 = interfaceC5122Z25;
                                    C9895h6 c9895h6 = new C9895h6(z10);
                                    int size = list5.size();
                                    C8382d c8382d = new C8382d(c9895h6, 29, list5);
                                    C9647G4 c9647g4 = new C9647G4(9, list5);
                                    C9180U6 c9180u65 = c9180u64;
                                    C9132P2 c9132p27 = c9132p23;
                                    boolean z11 = z10;
                                    C9181U7 c9181u74 = c9181u73;
                                    C9931l6 c9931l6 = new C9931l6(list5, c9181u74, z11, c9180u65, c9132p27);
                                    z10 = z11;
                                    c9180u64 = c9180u65;
                                    interfaceC0425y.mo988c(size, c8382d, c9647g4, new C6928a(c9931l6, true, -1091073711));
                                    c9181u73 = c9181u74;
                                    c9132p23 = c9132p27;
                                }
                                interfaceC5122Z25 = interfaceC5122Z19;
                                interfaceC5122Z24 = interfaceC5122Z18;
                            }
                        }
                        InterfaceC5122Z interfaceC5122Z27 = interfaceC5122Z17;
                        AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C3889g1(c9180u64, interfaceC5122Z27, list3, interfaceC5122Z11, interfaceC5122Z15, c5130d03, interfaceC5122Z4, interfaceC5122Z24, interfaceC5122Z25), true, 499652780), 3);
                        return C0900B.f3255a;
                    }
                };
                c9181u72 = c9181u7;
                c9132p22 = c9132p2;
                c5155q2.m8525i0(interfaceC5042c);
                m8497O6 = interfaceC5042c;
            } else {
                c9181u72 = c9181u7;
                c9132p22 = c9132p2;
            }
            c5155q2.m8536q(false);
            C5155q c5155q4 = c5155q2;
            AbstractC12295c.m19526c(m493a, m974a, m10192c, m577h, null, null, false, (InterfaceC5042c) m8497O6, c5155q4, 24960, 232);
            c5155q3 = c5155q4;
            c5155q3.m8536q(false);
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3939q1(c9181u72, c9132p22, i8, 15);
        }
    }

    /* renamed from: f */
    public static final void m11124f(final Activity activity, final boolean z8, boolean z9, final boolean z10, C5155q c5155q, int i8) {
        c5155q.m8509a0(-1358014964);
        int i9 = i8 | (c5155q.m8524i(activity) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8522h(z9) ? 256 : 128) | (c5155q.m8522h(z10) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10195X, c5155q);
            Boolean valueOf = Boolean.valueOf(z8);
            Boolean valueOf2 = Boolean.valueOf(z10);
            c5155q.m8506Y(-1746271574);
            int i10 = i9 & 7168;
            int i11 = i9 & 112;
            boolean m8524i = c5155q.m8524i(activity) | (i10 == 2048) | (i11 == 32);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8524i || m8497O == obj) {
                m8497O = new InterfaceC5042c() { // from class: i5.z5
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj2) {
                        WindowManager.LayoutParams attributes;
                        int i12;
                        AbstractC5444k.m9028h((C5089I) obj2, "$this$DisposableEffect");
                        Activity activity2 = activity;
                        Integer num = null;
                        Window window = activity2 != null ? activity2.getWindow() : null;
                        int i13 = Build.VERSION.SDK_INT;
                        boolean z11 = i13 >= 28;
                        if (z11 && window != null && (attributes = window.getAttributes()) != null) {
                            i12 = attributes.layoutInDisplayCutoutMode;
                            num = Integer.valueOf(i12);
                        }
                        if (window != null && z11 && !z10 && z8) {
                            WindowManager.LayoutParams attributes2 = window.getAttributes();
                            attributes2.layoutInDisplayCutoutMode = i13 >= 30 ? 3 : 1;
                            window.setAttributes(attributes2);
                        }
                        return new C0145s(window, 6, num);
                    }
                };
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8580e(activity, valueOf, valueOf2, (InterfaceC5042c) m8497O, c5155q);
            Boolean valueOf3 = Boolean.valueOf(z8);
            Boolean valueOf4 = Boolean.valueOf(z9);
            Boolean valueOf5 = Boolean.valueOf(z10);
            Boolean bool = (Boolean) m8606z.getValue();
            bool.getClass();
            Object[] objArr = {activity, valueOf3, valueOf4, valueOf5, bool};
            c5155q.m8506Y(-1224400529);
            boolean m8524i2 = c5155q.m8524i(activity) | (i11 == 32) | ((i9 & 896) == 256) | (i10 == 2048) | c5155q.m8520g(m8606z);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i2 || m8497O2 == obj) {
                Object c7800a5 = new C7800A5(activity, z8, z9, z10, m8606z, null);
                c5155q.m8525i0(c7800a5);
                m8497O2 = c7800a5;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O2, c5155q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4788m(activity, z8, z9, z10, i8, 1);
        }
    }

    /* renamed from: g */
    public static final boolean m11125g(String str) {
        for (int i8 = 0; i8 < str.length(); i8++) {
            char charAt = str.charAt(i8);
            if (AbstractC5444k.m9029i(charAt, 128) >= 0 || Character.isLetter(charAt)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public static C11512l m11126h(C11512l c11512l, long j8, long j9, long j10, boolean z8, boolean z9) {
        C11534z c11534z = (C11534z) ((C11465A) c11512l.f48961a.get(0)).f48698a.get(0);
        C4644B c4644b = new C4644B();
        AbstractC3489c.m6489z(j8 >= 0);
        c4644b.f18005a = j8;
        c4644b.m7691a(j9);
        c4644b.f18009e = z8;
        C4646C c4646c = new C4646C(c4644b);
        C1300c m7714a = c11534z.f49111a.m7714a();
        m7714a.f4448e = c4646c.m7692a();
        C4662M m2680a = m7714a.m2680a();
        C11469E c11469e = c11534z.f49116f;
        C11469E c11469e2 = z9 ? new C11469E(c11469e.f48709a, C8354n0.f35980q) : c11469e;
        C11533y m18810a = c11534z.m18810a();
        m18810a.f49105a = m2680a;
        AbstractC3489c.m6489z(j10 > 0);
        m18810a.f49108d = j10;
        m18810a.f49110f = c11469e2;
        C11534z c11534z2 = new C11534z(m18810a.f49105a, m18810a.f49106b, m18810a.f49107c, j10, m18810a.f49109e, c11469e2);
        C11512l m18772b = c11512l.m18772b();
        C8354n0 m13924t = AbstractC8318Q.m13924t(new C11465A(new C10375b(new C11534z[]{c11534z2})));
        AbstractC3489c.m6488y("The composition must contain at least one EditedMediaItemSequence.", !m13924t.isEmpty());
        m18772b.f48961a = AbstractC8318Q.m13922p(m13924t);
        return m18772b.m18771a();
    }

    /* renamed from: j */
    public static byte m11127j(long j8) {
        AbstractC3487a.m6349p(j8, "out of range: %s", (j8 >> 8) == 0);
        return (byte) j8;
    }

    /* renamed from: k */
    public static final InterfaceC6563b m11128k(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "<this>");
        if (serialDescriptor instanceof AbstractC11138b) {
            ((AbstractC11138b) serialDescriptor).getClass();
            return null;
        }
        if (serialDescriptor instanceof C11580Y) {
            return m11128k(((C11580Y) serialDescriptor).f49212a);
        }
        return null;
    }

    /* renamed from: l */
    public static final void m11129l(C2792A c2792a, SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(c2792a, "<this>");
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        m11128k(serialDescriptor);
    }

    /* renamed from: m */
    public static Intent m11130m(Context context, ComponentName componentName) {
        String m11131n = m11131n(context, componentName);
        if (m11131n == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), m11131n);
        return m11131n(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    /* renamed from: n */
    public static String m11131n(Context context, ComponentName componentName) {
        String string;
        PackageManager packageManager = context.getPackageManager();
        int i8 = Build.VERSION.SDK_INT;
        ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, i8 >= 29 ? 269222528 : i8 >= 24 ? 787072 : 640);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    /* renamed from: o */
    public static ArrayList m11132o(List list) {
        String id;
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaRoute2Info m17808b = AbstractC10935c0.m17808b(it.next());
            if (m17808b != null) {
                id = m17808b.getId();
                arrayList.add(id);
            }
        }
        return arrayList;
    }

    /* renamed from: p */
    public static C10747a m11133p(C10434b0 c10434b0) {
        int i8;
        int i9;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            return new C10747a(AbstractC8902n.m14843j(c10434b0));
        }
        TextPaint textPaint = new TextPaint(c10434b0.getPaint());
        if (i10 >= 23) {
            i8 = 1;
            i9 = 1;
        } else {
            i8 = 0;
            i9 = 0;
        }
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        if (i10 >= 23) {
            i8 = AbstractC8894f.m14766b(c10434b0);
            i9 = AbstractC8894f.m14768d(c10434b0);
        }
        if (c10434b0.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i10 < 28 || (c10434b0.getInputType() & 15) != 3) {
            boolean z8 = c10434b0.getLayoutDirection() == 1;
            switch (c10434b0.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z8) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(AbstractC8902n.m14834a(AbstractC8900l.m14811d(c10434b0.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new C10747a(textPaint, textDirectionHeuristic, i8, i9);
    }

    /* renamed from: q */
    public static InterfaceC7622h m11134q(InterfaceC7622h interfaceC7622h) {
        return !(interfaceC7622h instanceof C7624j) ? interfaceC7622h instanceof C7623i ? interfaceC7622h : interfaceC7622h instanceof Serializable ? new C7623i(interfaceC7622h) : new C7624j(interfaceC7622h) : interfaceC7622h;
    }

    /* renamed from: r */
    public static int m11135r(C1726K c1726k, int i8, int i9, int i10) {
        AbstractC3489c.m6489z(Math.max(Math.max(i8, i9), i10) <= 31);
        int i11 = (1 << i8) - 1;
        int i12 = (1 << i9) - 1;
        AbstractC6577C.m11738z(AbstractC6577C.m11738z(i11, i12), 1 << i10);
        if (c1726k.m3769b() < i8) {
            return -1;
        }
        int m3776i = c1726k.m3776i(i8);
        if (m3776i == i11) {
            if (c1726k.m3769b() < i9) {
                return -1;
            }
            int m3776i2 = c1726k.m3776i(i9);
            m3776i += m3776i2;
            if (m3776i2 == i12) {
                if (c1726k.m3769b() < i10) {
                    return -1;
                }
                return c1726k.m3776i(i10) + m3776i;
            }
        }
        return m3776i;
    }

    /* renamed from: s */
    public static String m11136s(int i8) {
        return i8 != -1 ? i8 != 0 ? String.valueOf(i8) : "RESULT_CANCELED" : "RESULT_OK";
    }

    /* renamed from: u */
    public static final C6455j m11137u(C10334d c10334d) {
        return new C6455j(Math.round(c10334d.f44135a), Math.round(c10334d.f44136b), Math.round(c10334d.f44137c), Math.round(c10334d.f44138d));
    }

    /* renamed from: v */
    public static void m11138v(TextView textView, int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            AbstractC8902n.m14846m(textView, i8);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i9 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i8 > Math.abs(i9)) {
            textView.setPadding(textView.getPaddingLeft(), i8 + i9, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* renamed from: w */
    public static void m11139w(TextView textView, int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException();
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i9 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i8 > Math.abs(i9)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i8 - i9);
        }
    }

    /* renamed from: x */
    public static void m11140x(TextView textView, int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException();
        }
        if (i8 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i8 - r0, 1.0f);
        }
    }

    /* renamed from: y */
    public static void m11141y(C1726K c1726k) {
        c1726k.m3787t(3);
        c1726k.m3787t(8);
        boolean m3775h = c1726k.m3775h();
        boolean m3775h2 = c1726k.m3775h();
        if (m3775h) {
            c1726k.m3787t(5);
        }
        if (m3775h2) {
            c1726k.m3787t(6);
        }
    }

    /* renamed from: z */
    public static void m11142z(C1726K c1726k) {
        int m3776i;
        int m3776i2 = c1726k.m3776i(2);
        if (m3776i2 == 0) {
            c1726k.m3787t(6);
            return;
        }
        int m11135r = m11135r(c1726k, 5, 8, 16) + 1;
        if (m3776i2 == 1) {
            c1726k.m3787t(m11135r * 7);
            return;
        }
        if (m3776i2 == 2) {
            boolean m3775h = c1726k.m3775h();
            int i8 = m3775h ? 1 : 5;
            int i9 = m3775h ? 7 : 5;
            int i10 = m3775h ? 8 : 6;
            int i11 = 0;
            while (i11 < m11135r) {
                if (c1726k.m3775h()) {
                    c1726k.m3787t(7);
                    m3776i = 0;
                } else {
                    if (c1726k.m3776i(2) == 3 && c1726k.m3776i(i9) * i8 != 0) {
                        c1726k.m3786s();
                    }
                    m3776i = c1726k.m3776i(i10) * i8;
                    if (m3776i != 0 && m3776i != 180) {
                        c1726k.m3786s();
                    }
                    c1726k.m3786s();
                }
                if (m3776i != 0 && m3776i != 180 && c1726k.m3775h()) {
                    i11++;
                }
                i11++;
            }
        }
    }

    /* renamed from: A */
    public abstract void mo11143A();

    /* renamed from: B */
    public abstract void mo11144B();

    /* renamed from: i */
    public boolean mo11145i() {
        return false;
    }

    /* renamed from: t */
    public void mo11146t() {
    }
}
