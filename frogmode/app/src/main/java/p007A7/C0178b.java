package p007A7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.cast.BinderC6681c;
import com.google.android.gms.internal.cast.C6570A0;
import com.google.android.gms.internal.cast.C6574B0;
import com.google.android.gms.internal.cast.C6578C0;
import com.google.android.gms.internal.cast.C6582D0;
import com.google.android.gms.internal.cast.C6586E0;
import com.google.android.gms.internal.cast.C6590F0;
import com.google.android.gms.internal.cast.C6594G0;
import com.google.android.gms.internal.cast.C6622N0;
import com.google.android.gms.internal.cast.C6626O0;
import com.google.android.gms.internal.cast.C6642S1;
import com.google.android.gms.internal.cast.C6644T;
import com.google.android.gms.internal.cast.C6671Z2;
import com.google.android.gms.internal.cast.C6672a;
import com.google.android.gms.internal.cast.C6676a3;
import com.google.android.gms.internal.cast.C6677b;
import com.google.android.gms.internal.cast.C6719l1;
import com.google.android.gms.internal.cast.C6730o0;
import com.google.android.gms.internal.cast.C6734p0;
import com.google.android.gms.internal.cast.C6758v0;
import com.google.android.gms.internal.cast.C6762w0;
import com.google.android.gms.internal.cast.C6766x0;
import com.google.android.gms.internal.cast.C6770y0;
import com.google.android.gms.internal.cast.C6774z0;
import java.io.IOException;
import java.math.BigInteger;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import org.chromium.net.UrlRequest;
import p020C2.C0445e;
import p026D.C0482E;
import p033D6.InterfaceC0639a;
import p038E3.C0765a;
import p038E3.C0796y;
import p042E7.C0937j;
import p049F5.C1096d;
import p050F6.AbstractC1148q;
import p055G2.RunnableC1218c;
import p058G5.C1299b;
import p067H5.AsyncTaskC1475b;
import p083J5.C1930b;
import p134P5.AbstractC3556s;
import p146R0.C3735m;
import p153R7.AbstractC4002a;
import p172U1.InterfaceC4647C0;
import p190W1.C5213a;
import p190W1.C5214b;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p266e7.AbstractC7049p;
import p270f2.AbstractC7128h;
import p270f2.C7121d0;
import p270f2.C7147q0;
import p270f2.C7152v;
import p270f2.C7156z;
import p271f3.InterfaceC7160d;
import p327l3.C9568a;
import p327l3.C9570c;
import p327l3.C9573f;
import p335m2.C10127h;
import p381r5.C10796f;
import p397t5.InterfaceC11135b;
import p421w5.C11832a;
import p429x5.C11893c;
import p438y5.InterfaceC12267d;
import p442z0.AbstractC12295c;
import p447z5.InterfaceC12465c;
import p449z7.C12476J;
import p449z7.InterfaceC12489j;

/* renamed from: A7.b */
/* loaded from: classes3.dex */
public final class C0178b implements InterfaceC12489j, InterfaceC7160d, InterfaceC11135b {

    /* renamed from: m */
    public final Object f632m;

    /* renamed from: n */
    public final Object f633n;

    /* renamed from: o */
    public Object f634o;

    /* renamed from: p */
    public Object f635p;

    /* renamed from: q */
    public Object f636q;

    public C0178b(C6644T c6644t, BinderC6681c binderC6681c, String str) {
        this.f632m = c6644t;
        this.f633n = binderC6681c;
        this.f636q = str;
        this.f635p = new C6642S1(this);
    }

    /* renamed from: A */
    public static void m427A(C0178b c0178b, C6676a3 c6676a3) {
        int i8 = c6676a3.f26957e;
        if (i8 == 2 && ((C6671Z2) c0178b.f634o) != null) {
            c0178b.m429C();
        }
        if (i8 == 2) {
            c0178b.f634o = new C6671Z2((C6644T) c0178b.f632m, (String) c0178b.f636q);
        } else {
            c0178b.f634o = c0178b.m428B();
        }
        C6671Z2 c6671z2 = (C6671Z2) c0178b.f634o;
        AbstractC3556s.m6544e(c6671z2);
        c6676a3.f26956d = c6671z2.f26943h;
        c6671z2.f26937b.add(c6676a3);
    }

    /* renamed from: B */
    public C6671Z2 m428B() {
        if (((C6671Z2) this.f634o) == null) {
            C6671Z2 c6671z2 = new C6671Z2((C6644T) this.f632m, (String) this.f636q);
            this.f634o = c6671z2;
            c6671z2.m11908b(1);
        }
        return (C6671Z2) this.f634o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: C */
    public void m429C() {
        long j8;
        C6758v0 c6758v0;
        char c6;
        C6671Z2 c6671z2 = (C6671Z2) this.f634o;
        if (c6671z2 != null) {
            C1096d c1096d = c6671z2.f26945j;
            if (c1096d != null) {
                c1096d.f3898l = null;
                c6671z2.f26945j = null;
            }
            C6758v0 m12051m = C6762w0.m12051m();
            m12051m.m11999c();
            C6762w0.m12058t((C6762w0) m12051m.f27051n, c6671z2.f26944i);
            String str = c6671z2.f26947l;
            if (str != null) {
                m12051m.m11999c();
                C6762w0.m12063y((C6762w0) m12051m.f27051n, str);
            }
            String str2 = c6671z2.f26948m;
            if (str2 != null) {
                m12051m.m11999c();
                C6762w0.m12059u((C6762w0) m12051m.f27051n, str2);
            }
            C6730o0 m12019l = C6734p0.m12019l();
            String str3 = C6671Z2.f26934o;
            m12019l.m11999c();
            C6734p0.m12021n((C6734p0) m12019l.f27051n, str3);
            m12019l.m11999c();
            C6734p0.m12020m((C6734p0) m12019l.f27051n, c6671z2.f26942g);
            C6734p0 c6734p0 = (C6734p0) m12019l.m11997a();
            m12051m.m11999c();
            C6762w0.m12056r((C6762w0) m12051m.f27051n, c6734p0);
            C6574B0 m11739l = C6578C0.m11739l();
            Object mo11802a = c6671z2.f26936a.mo11802a();
            if (mo11802a != null) {
                C6622N0 m11871l = C6626O0.m11871l();
                m11871l.m11999c();
                C6626O0.m11872m((C6626O0) m11871l.f27051n, (String) mo11802a);
                C6626O0 c6626o0 = (C6626O0) m11871l.m11997a();
                m11739l.m11999c();
                C6578C0.m11740m((C6578C0) m11739l.f27051n, c6626o0);
            }
            String str4 = c6671z2.f26946k;
            if (str4 != null) {
                try {
                    String replace = str4.replace("-", "");
                    j8 = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e3) {
                    Object[] objArr = {str4};
                    C1930b c1930b = C6671Z2.f26933n;
                    Log.w(c1930b.f6967a, c1930b.m3979d("receiverSessionId %s is not valid for hash", objArr), e3);
                    j8 = 0;
                }
                m11739l.m11999c();
                C6578C0.m11741n((C6578C0) m11739l.f27051n, j8);
            }
            List<C6676a3> list = c6671z2.f26937b;
            if (!list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (C6676a3 c6676a3 : list) {
                    c6676a3.getClass();
                    C6774z0 m11677l = C6570A0.m11677l();
                    m11677l.m11999c();
                    C6570A0.m11681p((C6570A0) m11677l.f27051n, c6676a3.f26957e);
                    int i8 = (int) (c6676a3.f26954b - c6676a3.f26956d);
                    m11677l.m11999c();
                    C6570A0.m11678m((C6570A0) m11677l.f27051n, i8);
                    Integer num = c6676a3.f26953a;
                    if (num != null) {
                        int intValue = num.intValue();
                        m11677l.m11999c();
                        C6570A0.m11679n((C6570A0) m11677l.f27051n, intValue);
                    }
                    Boolean bool = c6676a3.f26955c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        m11677l.m11999c();
                        C6570A0.m11680o((C6570A0) m11677l.f27051n, booleanValue);
                    }
                    arrayList.add((C6570A0) m11677l.m11997a());
                }
                m11739l.m11999c();
                C6578C0.m11742o((C6578C0) m11739l.f27051n, arrayList);
            }
            List<C6672a> list2 = c6671z2.f26938c;
            if (list2.isEmpty()) {
                c6758v0 = m12051m;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (C6672a c6672a : list2) {
                    c6672a.getClass();
                    C6590F0 m11808l = C6594G0.m11808l();
                    C6758v0 c6758v02 = m12051m;
                    int i9 = (int) (c6672a.f26950b - c6672a.f26951c);
                    m11808l.m11999c();
                    C6594G0.m11809m((C6594G0) m11808l.f27051n, i9);
                    int i10 = c6672a.f26949a;
                    int i11 = i10 != 1 ? i10 != 2 ? i10 != 3 ? 1 : 4 : 3 : 2;
                    m11808l.m11999c();
                    C6594G0.m11810n((C6594G0) m11808l.f27051n, i11);
                    arrayList2.add((C6594G0) m11808l.m11997a());
                    m12051m = c6758v02;
                }
                c6758v0 = m12051m;
                m11739l.m11999c();
                C6578C0.m11744q((C6578C0) m11739l.f27051n, arrayList2);
            }
            List<C6719l1> list3 = c6671z2.f26939d;
            if (!list3.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (C6719l1 c6719l1 : list3) {
                    c6719l1.getClass();
                    C6766x0 m12069l = C6770y0.m12069l();
                    String str5 = c6719l1.f27120a;
                    int i12 = 11;
                    switch (str5.hashCode()) {
                        case -1189611734:
                            if (str5.equals("queueInsert")) {
                                c6 = 11;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1109843021:
                            if (str5.equals("launch")) {
                                c6 = 20;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -940430091:
                            if (str5.equals("queueRemove")) {
                                c6 = '\r';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -936597225:
                            if (str5.equals("queueFetchItems")) {
                                c6 = 17;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -930425472:
                            if (str5.equals("setPlaybackDevices")) {
                                c6 = 21;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -921113364:
                            if (str5.equals("volume-mute")) {
                                c6 = 7;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -900560382:
                            if (str5.equals("skipAd")) {
                                c6 = 19;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -892481550:
                            if (str5.equals("status")) {
                                c6 = '\b';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -844665542:
                            if (str5.equals("queueUpdate")) {
                                c6 = '\f';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -810883302:
                            if (str5.equals("volume")) {
                                c6 = 5;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -402284771:
                            if (str5.equals("setPlaybackRate")) {
                                c6 = 18;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3327206:
                            if (str5.equals("load")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3363353:
                            if (str5.equals("mute")) {
                                c6 = 6;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3443508:
                            if (str5.equals("play")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3526264:
                            if (str5.equals("seek")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3540994:
                            if (str5.equals("stop")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 106440182:
                            if (str5.equals("pause")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 525402049:
                            if (str5.equals("queueFetchItemRange")) {
                                c6 = 16;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 913357482:
                            if (str5.equals("queueReorder")) {
                                c6 = 14;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1148867366:
                            if (str5.equals("trackStyle")) {
                                c6 = '\n';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1451542318:
                            if (str5.equals("activeTracks")) {
                                c6 = '\t';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1873161788:
                            if (str5.equals("queueFetchItemIds")) {
                                c6 = 15;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    switch (c6) {
                        case 0:
                            i12 = 2;
                            break;
                        case 1:
                            i12 = 3;
                            break;
                        case 2:
                            i12 = 4;
                            break;
                        case 3:
                            i12 = 5;
                            break;
                        case 4:
                            i12 = 6;
                            break;
                        case 5:
                            i12 = 7;
                            break;
                        case 6:
                            i12 = 8;
                            break;
                        case 7:
                            i12 = 9;
                            break;
                        case '\b':
                            i12 = 10;
                            break;
                        case '\t':
                            break;
                        case '\n':
                            i12 = 12;
                            break;
                        case 11:
                            i12 = 13;
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            i12 = 14;
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            i12 = 15;
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            i12 = 16;
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            i12 = 17;
                            break;
                        case 16:
                            i12 = 18;
                            break;
                        case 17:
                            i12 = 19;
                            break;
                        case 18:
                            i12 = 20;
                            break;
                        case 19:
                            i12 = 21;
                            break;
                        case 20:
                            i12 = 22;
                            break;
                        case 21:
                            i12 = 23;
                            break;
                        default:
                            i12 = 1;
                            break;
                    }
                    m12069l.m11999c();
                    C6770y0.m12074q((C6770y0) m12069l.f27051n, i12);
                    int i13 = (int) c6719l1.f27121b;
                    m12069l.m11999c();
                    C6770y0.m12070m((C6770y0) m12069l.f27051n, i13);
                    m12069l.m11999c();
                    C6770y0.m12071n((C6770y0) m12069l.f27051n, c6719l1.f27122c);
                    int i14 = (int) (c6719l1.f27123d - c6719l1.f27125f);
                    m12069l.m11999c();
                    C6770y0.m12072o((C6770y0) m12069l.f27051n, i14);
                    int i15 = (int) (c6719l1.f27124e - c6719l1.f27125f);
                    m12069l.m11999c();
                    C6770y0.m12073p((C6770y0) m12069l.f27051n, i15);
                    arrayList3.add((C6770y0) m12069l.m11997a());
                }
                m11739l.m11999c();
                C6578C0.m11743p((C6578C0) m11739l.f27051n, arrayList3);
            }
            Map map = c6671z2.f26940e;
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (C6677b c6677b : map.values()) {
                    c6677b.getClass();
                    C6582D0 m11803l = C6586E0.m11803l();
                    m11803l.m11999c();
                    C6586E0.m11807p((C6586E0) m11803l.f27051n, c6677b.f26962e);
                    int i16 = c6677b.f26961d.get();
                    m11803l.m11999c();
                    C6586E0.m11804m((C6586E0) m11803l.f27051n, i16);
                    int i17 = (int) (c6677b.f26958a - c6677b.f26960c);
                    m11803l.m11999c();
                    C6586E0.m11805n((C6586E0) m11803l.f27051n, i17);
                    int i18 = (int) (c6677b.f26959b - c6677b.f26960c);
                    m11803l.m11999c();
                    C6586E0.m11806o((C6586E0) m11803l.f27051n, i18);
                    arrayList4.add((C6586E0) m11803l.m11997a());
                }
                m11739l.m11999c();
                C6578C0.m11745r((C6578C0) m11739l.f27051n, arrayList4);
            }
            C6578C0 c6578c0 = (C6578C0) m11739l.m11997a();
            c6758v0.m11999c();
            C6758v0 c6758v03 = c6758v0;
            C6762w0.m12055q((C6762w0) c6758v03.f27051n, c6578c0);
            c6671z2.f26941f.m11877a((C6762w0) c6758v03.m11997a(), 233);
            this.f634o = null;
        }
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: a */
    public int mo430a(long j8) {
        long[] jArr = (long[]) this.f633n;
        int m9282a = AbstractC5617G.m9282a(jArr, j8, false);
        if (m9282a < jArr.length) {
            return m9282a;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0074, code lost:
    
        if (r5.getRunCount() == 1) goto L25;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bidi m431b(int i8) {
        Bidi bidi;
        boolean[] zArr = (boolean[]) this.f635p;
        boolean z8 = zArr[i8];
        ArrayList arrayList = (ArrayList) this.f633n;
        if (z8) {
            return (Bidi) arrayList.get(i8);
        }
        ArrayList arrayList2 = (ArrayList) this.f632m;
        int intValue = i8 == 0 ? 0 : ((Number) arrayList2.get(i8 - 1)).intValue();
        int intValue2 = ((Number) arrayList2.get(i8)).intValue();
        int i9 = intValue2 - intValue;
        char[] cArr = (char[]) this.f636q;
        if (cArr == null || cArr.length < i9) {
            cArr = new char[i9];
        }
        char[] cArr2 = cArr;
        Layout layout = (Layout) this.f634o;
        TextUtils.getChars(layout.getText(), intValue, intValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i9)) {
            bidi = new Bidi(cArr2, 0, null, 0, i9, layout.getParagraphDirection(layout.getLineForOffset(m446q(i8))) == -1 ? 1 : 0);
        }
        bidi = null;
        arrayList.set(i8, bidi);
        zArr[i8] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.f636q;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f636q = cArr2;
        return bidi;
    }

    /* renamed from: c */
    public boolean m432c(int i8) {
        ArrayList arrayList = (ArrayList) this.f633n;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C0765a c0765a = (C0765a) arrayList.get(i9);
            int i10 = c0765a.f2682a;
            if (i10 != 8) {
                if (i10 == 1) {
                    int i11 = c0765a.f2683b;
                    int i12 = c0765a.f2684c + i11;
                    while (i11 < i12) {
                        if (m438i(i11, i9 + 1) == i8) {
                            return true;
                        }
                        i11++;
                    }
                } else {
                    continue;
                }
            } else {
                if (m438i(c0765a.f2684c, i9 + 1) == i8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public void m433d() {
        ArrayList arrayList = (ArrayList) this.f633n;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((C0796y) this.f635p).m1819a((C0765a) arrayList.get(i8));
        }
        m452w(arrayList);
        ArrayList arrayList2 = (ArrayList) this.f632m;
        int size2 = arrayList2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            C0765a c0765a = (C0765a) arrayList2.get(i9);
            int i10 = c0765a.f2682a;
            C0796y c0796y = (C0796y) this.f635p;
            if (i10 == 1) {
                c0796y.m1819a(c0765a);
                c0796y.m1822d(c0765a.f2683b, c0765a.f2684c);
            } else if (i10 == 2) {
                c0796y.m1819a(c0765a);
                int i11 = c0765a.f2683b;
                int i12 = c0765a.f2684c;
                RecyclerView recyclerView = c0796y.f2857a;
                recyclerView.m10739K(i11, i12, true);
                recyclerView.f25344s0 = true;
                recyclerView.f25338p0.f2640b += i12;
            } else if (i10 == 4) {
                c0796y.m1819a(c0765a);
                c0796y.m1821c(c0765a.f2683b, c0765a.f2684c);
            } else if (i10 == 8) {
                c0796y.m1819a(c0765a);
                c0796y.m1823e(c0765a.f2683b, c0765a.f2684c);
            }
        }
        m452w(arrayList2);
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: e */
    public long mo434e(int i8) {
        return ((long[]) this.f633n)[i8];
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: f */
    public void mo435f(C0937j c0937j, IOException iOException) {
        AbstractC5444k.m9028h(c0937j, "call");
        ArrayList arrayList = (ArrayList) this.f632m;
        synchronized (arrayList) {
            arrayList.add(iOException);
        }
        ((CountDownLatch) this.f634o).countDown();
    }

    /* renamed from: g */
    public void m436g(C0765a c0765a) {
        int i8;
        C0482E c0482e;
        int i9 = c0765a.f2682a;
        if (i9 == 1 || i9 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int m453x = m453x(c0765a.f2683b, i9);
        int i10 = c0765a.f2683b;
        int i11 = c0765a.f2682a;
        if (i11 == 2) {
            i8 = 0;
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + c0765a);
            }
            i8 = 1;
        }
        int i12 = 1;
        int i13 = 1;
        while (true) {
            int i14 = c0765a.f2684c;
            c0482e = (C0482E) this.f634o;
            if (i12 >= i14) {
                break;
            }
            int m453x2 = m453x((i8 * i12) + c0765a.f2683b, c0765a.f2682a);
            int i15 = c0765a.f2682a;
            if (i15 == 2 ? m453x2 != m453x : !(i15 == 4 && m453x2 == m453x + 1)) {
                C0765a m449t = m449t(i15, m453x, i13);
                m437h(m449t, i10);
                c0482e.m1230K(m449t);
                if (c0765a.f2682a == 4) {
                    i10 += i13;
                }
                m453x = m453x2;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
        }
        c0482e.m1230K(c0765a);
        if (i13 > 0) {
            C0765a m449t2 = m449t(c0765a.f2682a, m453x, i13);
            m437h(m449t2, i10);
            c0482e.m1230K(m449t2);
        }
    }

    @Override // p033D6.InterfaceC0639a
    public Object get() {
        return new C11832a((Executor) ((InterfaceC0639a) this.f632m).get(), (C10796f) ((InterfaceC0639a) this.f633n).get(), (C11893c) ((C10127h) this.f634o).get(), (InterfaceC12267d) ((InterfaceC0639a) this.f635p).get(), (InterfaceC12465c) ((InterfaceC0639a) this.f636q).get());
    }

    /* renamed from: h */
    public void m437h(C0765a c0765a, int i8) {
        C0796y c0796y = (C0796y) this.f635p;
        c0796y.m1819a(c0765a);
        int i9 = c0765a.f2682a;
        if (i9 != 2) {
            if (i9 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            c0796y.m1821c(i8, c0765a.f2684c);
        } else {
            int i10 = c0765a.f2684c;
            RecyclerView recyclerView = c0796y.f2857a;
            recyclerView.m10739K(i8, i10, true);
            recyclerView.f25344s0 = true;
            recyclerView.f25338p0.f2640b += i10;
        }
    }

    /* renamed from: i */
    public int m438i(int i8, int i9) {
        ArrayList arrayList = (ArrayList) this.f633n;
        int size = arrayList.size();
        while (i9 < size) {
            C0765a c0765a = (C0765a) arrayList.get(i9);
            int i10 = c0765a.f2682a;
            if (i10 == 8) {
                int i11 = c0765a.f2683b;
                if (i11 == i8) {
                    i8 = c0765a.f2684c;
                } else {
                    if (i11 < i8) {
                        i8--;
                    }
                    if (c0765a.f2684c <= i8) {
                        i8++;
                    }
                }
            } else {
                int i12 = c0765a.f2683b;
                if (i12 > i8) {
                    continue;
                } else if (i10 == 2) {
                    int i13 = c0765a.f2684c;
                    if (i8 < i12 + i13) {
                        return -1;
                    }
                    i8 -= i13;
                } else if (i10 == 1) {
                    i8 += c0765a.f2684c;
                }
            }
            i9++;
        }
        return i8;
    }

    /* renamed from: j */
    public float m439j(int i8, boolean z8) {
        Layout layout = (Layout) this.f634o;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i8));
        if (i8 > lineEnd) {
            i8 = lineEnd;
        }
        return z8 ? layout.getPrimaryHorizontal(i8) : layout.getSecondaryHorizontal(i8);
    }

    /* renamed from: k */
    public float m440k(int i8, boolean z8, boolean z9) {
        int i9;
        int i10;
        int i11 = i8;
        if (!z9) {
            return m439j(i8, z8);
        }
        Layout layout = (Layout) this.f634o;
        int m7178t = AbstractC4002a.m7178t(layout, i11, z9);
        int lineStart = layout.getLineStart(m7178t);
        int lineEnd = layout.getLineEnd(m7178t);
        if (i11 != lineStart && i11 != lineEnd) {
            return m439j(i8, z8);
        }
        if (i11 == 0 || i11 == layout.getText().length()) {
            return m439j(i8, z8);
        }
        int m444o = m444o(i11, z9);
        boolean z10 = layout.getParagraphDirection(layout.getLineForOffset(m446q(m444o))) == -1;
        int m448s = m448s(lineEnd, lineStart);
        int m446q = m446q(m444o);
        int i12 = lineStart - m446q;
        int i13 = m448s - m446q;
        Bidi m431b = m431b(m444o);
        Bidi createLineBidi = m431b != null ? m431b.createLineBidi(i12, i13) : null;
        if (createLineBidi == null || createLineBidi.getRunCount() == 1) {
            boolean isRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z8 || z10 == isRtlCharAt) {
                z10 = !z10;
            }
            return i11 == lineStart ? z10 : !z10 ? layout.getLineLeft(m7178t) : layout.getLineRight(m7178t);
        }
        int runCount = createLineBidi.getRunCount();
        C3735m[] c3735mArr = new C3735m[runCount];
        for (int i14 = 0; i14 < runCount; i14++) {
            c3735mArr[i14] = new C3735m(createLineBidi.getRunStart(i14) + lineStart, createLineBidi.getRunLimit(i14) + lineStart, createLineBidi.getRunLevel(i14) % 2 == 1);
        }
        int runCount2 = createLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i15 = 0; i15 < runCount2; i15++) {
            bArr[i15] = (byte) createLineBidi.getRunLevel(i15);
        }
        Bidi.reorderVisually(bArr, 0, c3735mArr, 0, runCount);
        if (i11 == lineStart) {
            int i16 = 0;
            while (true) {
                if (i16 >= runCount) {
                    i10 = -1;
                    break;
                }
                if (c3735mArr[i16].f13531a == i11) {
                    i10 = i16;
                    break;
                }
                i16++;
            }
            boolean z11 = (z8 || z10 == c3735mArr[i10].f13533c) ? !z10 : z10;
            return (i10 == 0 && z11) ? layout.getLineLeft(m7178t) : (i10 != runCount - 1 || z11) ? z11 ? layout.getPrimaryHorizontal(c3735mArr[i10 - 1].f13531a) : layout.getPrimaryHorizontal(c3735mArr[i10 + 1].f13531a) : layout.getLineRight(m7178t);
        }
        if (i11 > m448s) {
            i11 = m448s(i11, lineStart);
        }
        int i17 = 0;
        while (true) {
            if (i17 >= runCount) {
                i9 = -1;
                break;
            }
            if (c3735mArr[i17].f13532b == i11) {
                i9 = i17;
                break;
            }
            i17++;
        }
        boolean z12 = (z8 || z10 == c3735mArr[i9].f13533c) ? z10 : !z10;
        return (i9 == 0 && z12) ? layout.getLineLeft(m7178t) : (i9 != runCount - 1 || z12) ? z12 ? layout.getPrimaryHorizontal(c3735mArr[i9 - 1].f13532b) : layout.getPrimaryHorizontal(c3735mArr[i9 + 1].f13532b) : layout.getLineRight(m7178t);
    }

    /* renamed from: l */
    public int m441l(int i8) {
        Layout layout = (Layout) this.f634o;
        return m448s(layout.getLineEnd(i8), layout.getLineStart(i8));
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: m */
    public List mo442m(long j8) {
        C9570c c9570c = (C9570c) this.f632m;
        ArrayList arrayList = new ArrayList();
        c9570c.m15874g(j8, c9570c.f40328h, arrayList);
        TreeMap treeMap = new TreeMap();
        c9570c.m15876i(j8, false, c9570c.f40328h, treeMap);
        HashMap hashMap = (HashMap) this.f635p;
        c9570c.m15875h(j8, (Map) this.f634o, hashMap, c9570c.f40328h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            Pair pair = (Pair) obj;
            String str = (String) ((HashMap) this.f636q).get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                C9573f c9573f = (C9573f) hashMap.get(pair.first);
                c9573f.getClass();
                arrayList2.add(new C5214b(null, null, null, decodeByteArray, c9573f.f40348c, 0, c9573f.f40350e, c9573f.f40347b, 0, Integer.MIN_VALUE, -3.4028235E38f, c9573f.f40351f, c9573f.f40352g, false, -16777216, c9573f.f40355j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C9573f c9573f2 = (C9573f) hashMap.get(entry.getKey());
            c9573f2.getClass();
            C5213a c5213a = (C5213a) entry.getValue();
            CharSequence charSequence = c5213a.f20963a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (C9568a c9568a : (C9568a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C9568a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c9568a), spannableStringBuilder.getSpanEnd(c9568a), (CharSequence) "");
            }
            for (int i9 = 0; i9 < spannableStringBuilder.length(); i9++) {
                if (spannableStringBuilder.charAt(i9) == ' ') {
                    int i10 = i9 + 1;
                    int i11 = i10;
                    while (i11 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i11) == ' ') {
                        i11++;
                    }
                    int i12 = i11 - i10;
                    if (i12 > 0) {
                        spannableStringBuilder.delete(i9, i12 + i9);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i13 = 0; i13 < spannableStringBuilder.length() - 1; i13++) {
                if (spannableStringBuilder.charAt(i13) == '\n') {
                    int i14 = i13 + 1;
                    if (spannableStringBuilder.charAt(i14) == ' ') {
                        spannableStringBuilder.delete(i14, i13 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i15 = 0; i15 < spannableStringBuilder.length() - 1; i15++) {
                if (spannableStringBuilder.charAt(i15) == ' ') {
                    int i16 = i15 + 1;
                    if (spannableStringBuilder.charAt(i16) == '\n') {
                        spannableStringBuilder.delete(i15, i16);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            c5213a.f20967e = c9573f2.f40348c;
            c5213a.f20968f = c9573f2.f40349d;
            c5213a.f20969g = c9573f2.f40350e;
            c5213a.f20970h = c9573f2.f40347b;
            c5213a.f20974l = c9573f2.f40351f;
            c5213a.f20973k = c9573f2.f40354i;
            c5213a.f20972j = c9573f2.f40353h;
            c5213a.f20978p = c9573f2.f40355j;
            arrayList2.add(c5213a.m8695a());
        }
        return arrayList2;
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: n */
    public int mo443n() {
        return ((long[]) this.f633n).length;
    }

    /* renamed from: o */
    public int m444o(int i8, boolean z8) {
        ArrayList arrayList = (ArrayList) this.f632m;
        int m2342e0 = AbstractC1148q.m2342e0(arrayList, Integer.valueOf(i8));
        int i9 = m2342e0 < 0 ? -(m2342e0 + 1) : m2342e0 + 1;
        if (z8 && i9 > 0) {
            int i10 = i9 - 1;
            if (i8 == ((Number) arrayList.get(i10)).intValue()) {
                return i10;
            }
        }
        return i9;
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: p */
    public void mo445p(C0937j c0937j, C12476J c12476j) {
        AbstractC5444k.m9028h(c0937j, "call");
        ArrayList arrayList = (ArrayList) this.f633n;
        ArrayList arrayList2 = (ArrayList) this.f632m;
        ((C0179c) this.f635p).getClass();
        C0179c.m456d(c12476j, (String) this.f636q, arrayList, arrayList2);
        ((CountDownLatch) this.f634o).countDown();
    }

    /* renamed from: q */
    public int m446q(int i8) {
        if (i8 == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.f632m).get(i8 - 1)).intValue();
    }

    /* renamed from: r */
    public boolean m447r() {
        return ((ArrayList) this.f632m).size() > 0;
    }

    /* renamed from: s */
    public int m448s(int i8, int i9) {
        while (i8 > i9) {
            char charAt = ((Layout) this.f634o).getText().charAt(i8 - 1);
            if (charAt != ' ' && charAt != '\n' && charAt != 5760 && ((AbstractC5444k.m9029i(charAt, 8192) < 0 || AbstractC5444k.m9029i(charAt, 8202) > 0 || charAt == 8199) && charAt != 8287 && charAt != 12288)) {
                return i8;
            }
            i8--;
        }
        return i8;
    }

    /* renamed from: t */
    public C0765a m449t(int i8, int i9, int i10) {
        C0765a c0765a = (C0765a) ((C0482E) this.f634o).m1238g();
        if (c0765a != null) {
            c0765a.f2682a = i8;
            c0765a.f2683b = i9;
            c0765a.f2684c = i10;
            return c0765a;
        }
        C0765a c0765a2 = new C0765a();
        c0765a2.f2682a = i8;
        c0765a2.f2683b = i9;
        c0765a2.f2684c = i10;
        return c0765a2;
    }

    /* renamed from: u */
    public void m450u() {
        if (!((C7156z) this.f636q).f28818w) {
            ((C7147q0) this.f634o).m12480f(new C7152v((C7156z) this.f636q, 3), true);
            return;
        }
        ((Executor) this.f632m).execute(new RunnableC1218c(16, (InterfaceC4647C0) this.f633n));
        AbstractC7128h.m12463c();
    }

    /* renamed from: v */
    public void m451v(C0765a c0765a) {
        ((ArrayList) this.f633n).add(c0765a);
        int i8 = c0765a.f2682a;
        C0796y c0796y = (C0796y) this.f635p;
        if (i8 == 1) {
            c0796y.m1822d(c0765a.f2683b, c0765a.f2684c);
            return;
        }
        if (i8 == 2) {
            int i9 = c0765a.f2683b;
            int i10 = c0765a.f2684c;
            RecyclerView recyclerView = c0796y.f2857a;
            recyclerView.m10739K(i9, i10, false);
            recyclerView.f25344s0 = true;
            return;
        }
        if (i8 == 4) {
            c0796y.m1821c(c0765a.f2683b, c0765a.f2684c);
        } else if (i8 == 8) {
            c0796y.m1823e(c0765a.f2683b, c0765a.f2684c);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + c0765a);
        }
    }

    /* renamed from: w */
    public void m452w(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C0765a c0765a = (C0765a) arrayList.get(i8);
            c0765a.getClass();
            ((C0482E) this.f634o).m1230K(c0765a);
        }
        arrayList.clear();
    }

    /* renamed from: x */
    public int m453x(int i8, int i9) {
        int i10;
        int i11;
        ArrayList arrayList = (ArrayList) this.f633n;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0765a c0765a = (C0765a) arrayList.get(size);
            int i12 = c0765a.f2682a;
            if (i12 == 8) {
                int i13 = c0765a.f2683b;
                int i14 = c0765a.f2684c;
                if (i13 < i14) {
                    i11 = i13;
                    i10 = i14;
                } else {
                    i10 = i13;
                    i11 = i14;
                }
                if (i8 < i11 || i8 > i10) {
                    if (i8 < i13) {
                        if (i9 == 1) {
                            c0765a.f2683b = i13 + 1;
                            c0765a.f2684c = i14 + 1;
                        } else if (i9 == 2) {
                            c0765a.f2683b = i13 - 1;
                            c0765a.f2684c = i14 - 1;
                        }
                    }
                } else if (i11 == i13) {
                    if (i9 == 1) {
                        c0765a.f2684c = i14 + 1;
                    } else if (i9 == 2) {
                        c0765a.f2684c = i14 - 1;
                    }
                    i8++;
                } else {
                    if (i9 == 1) {
                        c0765a.f2683b = i13 + 1;
                    } else if (i9 == 2) {
                        c0765a.f2683b = i13 - 1;
                    }
                    i8--;
                }
            } else {
                int i15 = c0765a.f2683b;
                if (i15 <= i8) {
                    if (i12 == 1) {
                        i8 -= c0765a.f2684c;
                    } else if (i12 == 2) {
                        i8 += c0765a.f2684c;
                    }
                } else if (i9 == 1) {
                    c0765a.f2683b = i15 + 1;
                } else if (i9 == 2) {
                    c0765a.f2683b = i15 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C0765a c0765a2 = (C0765a) arrayList.get(size2);
            int i16 = c0765a2.f2682a;
            C0482E c0482e = (C0482E) this.f634o;
            if (i16 == 8) {
                int i17 = c0765a2.f2684c;
                if (i17 == c0765a2.f2683b || i17 < 0) {
                    arrayList.remove(size2);
                    c0482e.m1230K(c0765a2);
                }
            } else if (c0765a2.f2684c <= 0) {
                arrayList.remove(size2);
                c0482e.m1230K(c0765a2);
            }
        }
        return i8;
    }

    /* renamed from: y */
    public void m454y(Uri uri) {
        int i8;
        if (uri == null) {
            m455z();
            return;
        }
        if (uri.equals((Uri) this.f634o)) {
            return;
        }
        m455z();
        this.f634o = uri;
        C1299b c1299b = (C1299b) this.f633n;
        int i9 = c1299b.f4442n;
        Context context = (Context) this.f632m;
        if (i9 == 0 || (i8 = c1299b.f4443o) == 0) {
            this.f635p = new AsyncTaskC1475b(context, 0, 0, this);
        } else {
            this.f635p = new AsyncTaskC1475b(context, i9, i8, this);
        }
        AsyncTaskC1475b asyncTaskC1475b = (AsyncTaskC1475b) this.f635p;
        AbstractC3556s.m6544e(asyncTaskC1475b);
        Uri uri2 = (Uri) this.f634o;
        AbstractC3556s.m6544e(uri2);
        asyncTaskC1475b.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    /* renamed from: z */
    public void m455z() {
        AsyncTaskC1475b asyncTaskC1475b = (AsyncTaskC1475b) this.f635p;
        if (asyncTaskC1475b != null) {
            asyncTaskC1475b.cancel(true);
            this.f635p = null;
        }
        this.f634o = null;
    }

    public C0178b(Context context) {
        this(context, new C1299b(-1, 0, 0));
    }

    public C0178b(Context context, C1299b c1299b) {
        this.f632m = context;
        this.f633n = c1299b;
        m455z();
    }

    public C0178b(InterfaceC0639a interfaceC0639a, InterfaceC0639a interfaceC0639a2, C10127h c10127h, InterfaceC0639a interfaceC0639a3, InterfaceC0639a interfaceC0639a4) {
        this.f632m = interfaceC0639a;
        this.f633n = interfaceC0639a2;
        this.f634o = c10127h;
        this.f635p = interfaceC0639a3;
        this.f636q = interfaceC0639a4;
    }

    public C0178b(Layout layout) {
        this.f634o = layout;
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        do {
            int m12351Z0 = AbstractC7049p.m12351Z0(((Layout) this.f634o).getText(), '\n', i8, 4);
            i8 = m12351Z0 < 0 ? ((Layout) this.f634o).getText().length() : m12351Z0 + 1;
            arrayList.add(Integer.valueOf(i8));
        } while (i8 < ((Layout) this.f634o).getText().length());
        this.f632m = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i9 = 0; i9 < size; i9++) {
            arrayList2.add(null);
        }
        this.f633n = arrayList2;
        this.f635p = new boolean[((ArrayList) this.f632m).size()];
        ((ArrayList) this.f632m).size();
    }

    public C0178b(C9570c c9570c, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.f632m = c9570c;
        this.f635p = hashMap2;
        this.f636q = hashMap3;
        this.f634o = Collections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i8 = 0;
        c9570c.m15872d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i8] = ((Long) it.next()).longValue();
            i8++;
        }
        this.f633n = jArr;
    }

    public C0178b(C0796y c0796y) {
        this.f634o = new C0482E(30, 9);
        this.f632m = new ArrayList();
        this.f633n = new ArrayList();
        this.f635p = c0796y;
        this.f636q = new C0445e(3, this);
    }

    public C0178b(ArrayList arrayList, CountDownLatch countDownLatch, C0179c c0179c, String str, ArrayList arrayList2) {
        this.f632m = arrayList;
        this.f634o = countDownLatch;
        this.f635p = c0179c;
        this.f636q = str;
        this.f633n = arrayList2;
    }

    public C0178b(C7156z c7156z, Executor executor, InterfaceC4647C0 interfaceC4647C0, C7147q0 c7147q0, C7121d0 c7121d0) {
        this.f636q = c7156z;
        this.f632m = executor;
        this.f633n = interfaceC4647C0;
        this.f634o = c7147q0;
        this.f635p = c7121d0;
    }
}
