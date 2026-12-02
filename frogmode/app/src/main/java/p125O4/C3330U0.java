package p125O4;

import android.content.Context;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p003A2.C0031B0;
import p003A2.C0097u;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p058G5.C1300c;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.C3173d;
import p172U1.C4662M;
import p172U1.C4711s;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p236b2.C6319e;
import p279g2.C7449m0;
import p293h7.C7691l;
import p293h7.InterfaceC7631D;
import p339m6.AbstractC10183h;
import p349o.AbstractC10303E;
import p367q.ExecutorC10653a;

/* renamed from: O4.U0 */
/* loaded from: classes3.dex */
public final class C3330U0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11971q;

    /* renamed from: r */
    public final /* synthetic */ C3374e0 f11972r;

    /* renamed from: s */
    public final /* synthetic */ Context f11973s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3330U0(C3374e0 c3374e0, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11972r = c3374e0;
        this.f11973s = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3330U0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3330U0(this.f11972r, this.f11973s, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v23, types: [F6.z] */
    /* JADX WARN: Type inference failed for: r7v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v8, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C0097u c0097u;
        Object m13309t;
        ?? r72;
        Object obj2;
        Object obj3;
        String sb;
        List list;
        int i8 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f11971q;
        C3374e0 c3374e0 = this.f11972r;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            C1300c c1300c = new C1300c();
            c1300c.m2686g(c3374e0.f12176b);
            if (c3374e0.m6064i()) {
                c1300c.f4447d = "application/x-mpegURL";
            }
            C3467y0 c3467y0 = C3467y0.f12539a;
            String str = c3374e0.f12176b;
            Context context = this.f11973s;
            C4662M m6269e = c3467y0.m6269e(context, str, c1300c);
            C3355a1 c3355a1 = C3355a1.f12085a;
            C6319e m6272m = c3467y0.m6272m(context);
            if (c3374e0.m6064i()) {
                ?? hlsMediaSource$Factory = new HlsMediaSource$Factory(m6272m);
                hlsMediaSource$Factory.f24932j = false;
                c0097u = hlsMediaSource$Factory;
            } else {
                c0097u = new C0097u(m6272m);
            }
            AbstractC10183h m12946b = C7449m0.m12946b(c0097u, m6269e);
            this.f11971q = 1;
            C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(this));
            c7691l.m13310u();
            m12946b.mo11832c(new RunnableC3310P(m12946b, c7691l, i8), new ExecutorC10653a(1));
            c7691l.m13312w(new C3314Q(m12946b, 1));
            m13309t = c7691l.m13309t();
            if (m13309t == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            m13309t = obj;
        }
        AbstractC5444k.m9027g(m13309t, "access$awaitResult(...)");
        C0031B0 c0031b0 = (C0031B0) m13309t;
        C4711s m5819l0 = AbstractC3265D2.m5819l0(c0031b0);
        C0911j c0911j = null;
        if (m5819l0 == null || (list = m5819l0.f18567q) == null) {
            r72 = 0;
        } else {
            List list2 = list;
            r72 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                r72.add(AbstractC3265D2.m5805e0((byte[]) it.next()));
            }
        }
        if (r72 == 0) {
            r72 = C1157z.f3959m;
        }
        Iterable iterable = (Iterable) r72;
        Iterator it2 = iterable.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            byte[] bArr = (byte[]) obj2;
            if (bArr.length != 0 && (bArr[0] & 31) == 7) {
                break;
            }
        }
        byte[] bArr2 = (byte[]) obj2;
        Iterator it3 = iterable.iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = it3.next();
            byte[] bArr3 = (byte[]) obj3;
            if (bArr3.length != 0 && (bArr3[0] & 31) == 8) {
                break;
            }
        }
        byte[] bArr4 = (byte[]) obj3;
        if (bArr2 != null && bArr4 != null) {
            c0911j = new C0911j(bArr2, bArr4);
        }
        if (c0911j == null) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            String str2 = c3374e0.f12175a;
            boolean m6064i = c3374e0.m6064i();
            C4711s m5819l02 = AbstractC3265D2.m5819l0(c0031b0);
            if (m5819l02 == null) {
                sb = "video=none groups=" + c0031b0.f58a;
            } else {
                List list3 = m5819l02.f18567q;
                AbstractC5444k.m9027g(list3, "initializationData");
                List list4 = list3;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
                Iterator it4 = list4.iterator();
                while (it4.hasNext()) {
                    arrayList.add(AbstractC3265D2.m5805e0((byte[]) it4.next()));
                }
                String m2306R0 = AbstractC1147p.m2306R0(arrayList, "/", null, null, 0, null, new C3173d(14), 30);
                String str3 = m5819l02.f18561k;
                if (str3 == null) {
                    str3 = "none";
                }
                int size = list3.size();
                if (m2306R0.length() == 0) {
                    m2306R0 = "none";
                }
                StringBuilder sb2 = new StringBuilder("video=");
                AbstractC0203L.m525z(sb2, m5819l02.f18564n, " codecs=", str3, " csd=");
                sb2.append(size);
                sb2.append(" nalTypes=");
                sb2.append((Object) m2306R0);
                sb = sb2.toString();
            }
            StringBuilder sb3 = new StringBuilder("Episode export source csd unusable id=");
            sb3.append(str2);
            sb3.append(" adaptive=");
            sb3.append(m6064i);
            sb3.append(" ");
            AbstractC10303E.m16442F(sb3, sb, c3057n0);
        }
        return c0911j;
    }
}
