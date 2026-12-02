package p003A2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.anilili.playback.PlaybackService;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import p019C1.C0431a;
import p020C2.InterfaceC0447g;
import p039E4.C0812O;
import p041E6.C0913l;
import p050F6.AbstractC1148q;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1746r;
import p091K4.C2471i9;
import p109M4.C3057n0;
import p125O4.AbstractC3425o1;
import p125O4.C3415m1;
import p125O4.C3440r1;
import p137Q0.C3625f;
import p172U1.C4708q0;
import p172U1.C4726z0;
import p174U3.AbstractC4759u;
import p189W0.C5184J;
import p189W0.C5206t;
import p189W0.InterfaceC5186L;
import p190W1.C5214b;
import p190W1.C5215c;
import p194W5.C5429g;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5622e;
import p199X1.InterfaceC5627j;
import p225a2.C5889m;
import p225a2.InterfaceC5870E;
import p246c3.C6487q;
import p266e7.AbstractC7056w;
import p270f2.InterfaceC7097I;
import p271f3.C7157a;
import p276g.C7330a;
import p276g.InterfaceC7331b;
import p292h6.InterfaceC7618d;
import p300i5.AbstractC7913L8;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: A2.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0061c implements InterfaceC7618d, InterfaceC5627j, InterfaceC1746r, InterfaceC7331b, InterfaceC5870E, InterfaceC5186L, InterfaceC7097I, InterfaceC0447g {

    /* renamed from: m */
    public final /* synthetic */ int f156m;

    public /* synthetic */ C0061c(int i8) {
        this.f156m = i8;
    }

    @Override // p270f2.InterfaceC7097I
    /* renamed from: a */
    public void mo181a(C4726z0 c4726z0) {
        switch (this.f156m) {
            case 26:
                AbstractC5622e.m9358e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", c4726z0);
                break;
            default:
                AbstractC5622e.m9358e("DebugViewShaderProgram", "Exception caught by errorListener.", c4726z0);
                break;
        }
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        switch (this.f156m) {
            case 2:
                ((C0082m0) obj).f290b.mo15226a();
                break;
            default:
                ((ExecutorService) obj).shutdown();
                break;
        }
    }

    @Override // p292h6.InterfaceC7618d
    public Object apply(Object obj) {
        switch (this.f156m) {
            case 0:
                return ((InterfaceC1743o) obj).mo329d().getClass().getSimpleName();
            case 1:
                return AbstractC8318Q.m13922p(AbstractC8367u.m13974F(new C0061c(3), ((InterfaceC0037F) obj).mo74o().f59b));
            case 3:
                return Integer.valueOf(((C4708q0) obj).f18451c);
            case 4:
                return Long.valueOf(((C7157a) obj).f28821b);
            case 5:
                return Long.valueOf(((C7157a) obj).f28822c);
            case 6:
                C0031B0 c0031b0 = (C0031B0) obj;
                c0031b0.getClass();
                Bundle bundle = new Bundle();
                C8354n0 c8354n0 = c0031b0.f59b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(c8354n0.f35982p);
                C8316O listIterator = c8354n0.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((C4708q0) listIterator.next()).m7803d());
                }
                bundle.putParcelableArrayList(C0031B0.f57e, arrayList);
                return bundle;
            case 21:
                return Integer.valueOf(((C5214b) obj).f21018r);
            case 25:
                return (C6487q) obj;
            default:
                long j8 = ((C7157a) obj).f28821b;
                if (j8 == -9223372036854775807L) {
                    j8 = 0;
                }
                return Long.valueOf(j8);
        }
    }

    @Override // p072I2.InterfaceC1746r
    /* renamed from: b */
    public InterfaceC1746r mo182b() {
        return this;
    }

    @Override // p020C2.InterfaceC0447g
    /* renamed from: c */
    public void mo183c(C5215c c5215c) {
    }

    @Override // p020C2.InterfaceC0447g
    /* renamed from: d */
    public /* synthetic */ void mo184d(List list) {
    }

    @Override // p072I2.InterfaceC1746r
    /* renamed from: e */
    public InterfaceC1746r mo185e(C5429g c5429g) {
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0132, code lost:
    
        if (r5 > 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01a7, code lost:
    
        if (r0 == null) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014f  */
    @Override // p276g.InterfaceC7331b
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo186f(Object obj) {
        Object m7903z;
        C3440r1 c3440r1;
        Long l8;
        Long l9;
        boolean m9023c;
        C3415m1 c3415m1;
        Bundle extras;
        Object m7903z2;
        Object m7903z3;
        Bundle extras2;
        Object m7903z4;
        Long valueOf;
        Object m7903z5;
        C7330a c7330a = (C7330a) obj;
        AbstractC5444k.m9028h(c7330a, "result");
        C3415m1 c3415m12 = null;
        String string = AbstractC3425o1.m6109b().getString("session", null);
        if (string != null) {
            try {
                m7903z = (C3440r1) AbstractC3425o1.f12384a.m19038b(string, C3440r1.Companion.serializer());
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            c3440r1 = (C3440r1) m7903z;
        } else {
            c3440r1 = null;
        }
        if (c3440r1 == null) {
            return;
        }
        AbstractC3425o1.m6109b().edit().remove("session").apply();
        Intent intent = c7330a.f30103n;
        if (intent == null || (extras2 = intent.getExtras()) == null) {
            l8 = null;
        } else {
            Iterator it = AbstractC1148q.m2345h0("position", "extra_position").iterator();
            while (true) {
                if (it.hasNext()) {
                    try {
                        m7903z5 = Integer.valueOf(extras2.getInt((String) it.next(), -1));
                    } catch (Throwable th2) {
                        m7903z5 = AbstractC4759u.m7903z(th2);
                    }
                    if (m7903z5 instanceof C0913l) {
                        m7903z5 = -1;
                    }
                    int intValue = ((Number) m7903z5).intValue();
                    if (intValue > 0) {
                        valueOf = Long.valueOf(intValue);
                        break;
                    }
                } else {
                    try {
                        m7903z4 = Long.valueOf(extras2.getLong("extra_position", -1L));
                    } catch (Throwable th3) {
                        m7903z4 = AbstractC4759u.m7903z(th3);
                    }
                    if (m7903z4 instanceof C0913l) {
                        m7903z4 = -1L;
                    }
                    long longValue = ((Number) m7903z4).longValue();
                    valueOf = Long.valueOf(longValue);
                    if (longValue <= 0) {
                        valueOf = null;
                    }
                }
            }
            l8 = valueOf;
        }
        if (intent != null && (extras = intent.getExtras()) != null) {
            Iterator it2 = AbstractC1148q.m2345h0("duration", "extra_duration").iterator();
            while (true) {
                if (it2.hasNext()) {
                    try {
                        m7903z3 = Integer.valueOf(extras.getInt((String) it2.next(), -1));
                    } catch (Throwable th4) {
                        m7903z3 = AbstractC4759u.m7903z(th4);
                    }
                    if (m7903z3 instanceof C0913l) {
                        m7903z3 = -1;
                    }
                    int intValue2 = ((Number) m7903z3).intValue();
                    if (intValue2 > 0) {
                        l9 = Long.valueOf(intValue2);
                        break;
                    }
                } else {
                    try {
                        m7903z2 = Long.valueOf(extras.getLong("extra_duration", -1L));
                    } catch (Throwable th5) {
                        m7903z2 = AbstractC4759u.m7903z(th5);
                    }
                    if (m7903z2 instanceof C0913l) {
                        m7903z2 = -1L;
                    }
                    long longValue2 = ((Number) m7903z2).longValue();
                    l9 = Long.valueOf(longValue2);
                }
            }
            m9023c = AbstractC5444k.m9023c(intent == null ? intent.getStringExtra("end_by") : null, "playback_completion");
            C3057n0 c3057n0 = C3057n0.f11008a;
            int i8 = c7330a.f30102m;
            Object valueOf2 = i8 != -1 ? "ok" : Integer.valueOf(i8);
            Object obj2 = l8 != null ? "none" : l8;
            Object obj3 = l9 != null ? l9 : "none";
            StringBuilder sb = new StringBuilder("External player returned id=");
            int i9 = c3440r1.f12426a;
            sb.append(i9);
            sb.append(" episode=");
            double d8 = c3440r1.f12427b;
            sb.append(d8);
            sb.append(" result=");
            sb.append(valueOf2);
            sb.append(" positionMs=");
            sb.append(obj2);
            sb.append(" durationMs=");
            sb.append(obj3);
            sb.append(" completed=");
            sb.append(m9023c);
            c3057n0.m5415e(sb.toString());
            if (l9 != null) {
                if (l9.longValue() <= 0) {
                    l9 = null;
                }
            }
            long j8 = c3440r1.f12428c;
            l9 = j8 <= 0 ? Long.valueOf(j8) : null;
            if (m9023c) {
                if (l8 != null) {
                    if (l8.longValue() <= 0) {
                        l8 = null;
                    }
                    if (l8 != null) {
                        long longValue3 = l8.longValue();
                        if (l9 != null) {
                            c3415m1 = new C3415m1(longValue3, l9.longValue(), AbstractC7913L8.m13543o(c3440r1.f12427b, longValue3, l9.longValue()));
                            c3415m12 = c3415m1;
                        }
                    }
                }
                if (c3415m12 == null) {
                }
            } else {
                if (l9 != null) {
                    long longValue4 = l9.longValue();
                    c3415m1 = new C3415m1(longValue4, longValue4, true);
                    c3415m12 = c3415m1;
                    if (c3415m12 == null) {
                        return;
                    }
                    long j9 = c3415m12.f12330b;
                    if (j9 > 0) {
                        C0812O c0812o = C0812O.f2913a;
                        C0812O.m1865v(c3440r1.f12426a, c3440r1.f12427b, c3415m12.f12329a, j9);
                    }
                    if (c3415m12.f12331c) {
                        C0812O c0812o2 = C0812O.f2913a;
                        Integer num = c3440r1.f12429d;
                        double d9 = c3440r1.f12427b;
                        C0812O.m1857m(c3440r1.f12426a, d9, c3440r1.f12430e, c3440r1.f12431f, num != null && ((int) d9) >= num.intValue(), num);
                        int i10 = (int) d8;
                        if (i10 >= 1 && d8 % 1.0d == 0.0d && C0812O.m1847c(i9)) {
                            C0812O.m1851g(i9, i10, num);
                            return;
                        }
                        return;
                    }
                    return;
                }
                c3415m12 = new C3415m1(0L, 0L, true);
                if (c3415m12 == null) {
                }
            }
        }
        l9 = null;
        m9023c = AbstractC5444k.m9023c(intent == null ? intent.getStringExtra("end_by") : null, "playback_completion");
        C3057n0 c3057n02 = C3057n0.f11008a;
        int i82 = c7330a.f30102m;
        if (i82 != -1) {
        }
        if (l8 != null) {
        }
        if (l9 != null) {
        }
        StringBuilder sb2 = new StringBuilder("External player returned id=");
        int i92 = c3440r1.f12426a;
        sb2.append(i92);
        sb2.append(" episode=");
        double d82 = c3440r1.f12427b;
        sb2.append(d82);
        sb2.append(" result=");
        sb2.append(valueOf2);
        sb2.append(" positionMs=");
        sb2.append(obj2);
        sb2.append(" durationMs=");
        sb2.append(obj3);
        sb2.append(" completed=");
        sb2.append(m9023c);
        c3057n02.m5415e(sb2.toString());
        if (l9 != null) {
        }
        long j82 = c3440r1.f12428c;
        if (j82 <= 0) {
        }
        if (m9023c) {
        }
    }

    @Override // p225a2.InterfaceC5870E
    /* renamed from: g */
    public Uri mo187g(Uri uri) {
        return uri;
    }

    @Override // p189W0.InterfaceC5186L
    /* renamed from: h */
    public C5184J mo188h(C3625f c3625f) {
        return new C5184J(c3625f, C5206t.f20950a);
    }

    @Override // p225a2.InterfaceC5870E
    /* renamed from: i */
    public C5889m mo189i(C5889m c5889m) {
        Object obj;
        String str;
        C0431a c0431a = PlaybackService.f26556M;
        AbstractC5444k.m9028h(c5889m, "dataSpec");
        Iterator it = c5889m.f23183e.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC7056w.m12384B0((String) ((Map.Entry) obj).getKey(), "Referer", true)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null || (str = (String) entry.getValue()) == null) {
            str = PlaybackService.f26565V;
        }
        String uri = c5889m.f23179a.toString();
        AbstractC5444k.m9027g(uri, "toString(...)");
        String m4686c = C2471i9.m4686c(uri, str);
        return uri.equals(m4686c) ? c5889m : new C5889m(Uri.parse(m4686c), c5889m.f23180b, c5889m.f23181c, c5889m.f23182d, c5889m.f23183e, c5889m.f23184f, c5889m.f23185g, c5889m.f23186h, c5889m.f23187i);
    }

    /* renamed from: j */
    public Constructor m190j() {
        switch (this.f156m) {
            case 8:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(InterfaceC1743o.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(InterfaceC1743o.class).getConstructor(null);
        }
    }

    @Override // p072I2.InterfaceC1746r
    /* renamed from: k */
    public InterfaceC1746r mo191k(boolean z8) {
        return this;
    }

    @Override // p072I2.InterfaceC1746r
    /* renamed from: m */
    public InterfaceC1743o[] mo192m(Uri uri, Map map) {
        return new InterfaceC1743o[0];
    }
}
