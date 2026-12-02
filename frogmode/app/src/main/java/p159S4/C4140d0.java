package p159S4;

import android.content.Context;
import android.content.Intent;
import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p041E6.C0900B;
import p041E6.C0914m;
import p043F.C0966e;
import p050F6.AbstractC1148q;
import p069I.C1522f;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p202X4.C5655a;
import p239b5.AbstractC6426z0;
import p264e5.C6956G;
import p293h7.AbstractC7635F;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p398t7.C11145i;
import p414v7.C11620u;

/* renamed from: S4.d0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4140d0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f15319m;

    /* renamed from: n */
    public final /* synthetic */ int f15320n;

    /* renamed from: o */
    public final /* synthetic */ Object f15321o;

    /* renamed from: p */
    public final /* synthetic */ Object f15322p;

    public /* synthetic */ C4140d0(int i8, C0966e c0966e, C10207e c10207e) {
        this.f15319m = 4;
        this.f15321o = c10207e;
        this.f15322p = c0966e;
        this.f15320n = i8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        Object m7903z;
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f15321o;
        Object obj2 = this.f15322p;
        int i8 = this.f15320n;
        switch (this.f15319m) {
            case 0:
                Context context = (Context) obj;
                C1522f c1522f = AbstractC4167m0.f15566a;
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", AbstractC4881d.m8100d0(new C5655a(i8)));
                String str = (String) obj2;
                if (str != null) {
                    intent.putExtra("android.intent.extra.TITLE", str);
                }
                if (str == null) {
                    str = "Share link";
                }
                try {
                    context.startActivity(Intent.createChooser(intent, str));
                    m7903z = c0900b;
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    AbstractC10303E.m16440D("Detail share link failed id=", i8, C3057n0.f11008a, m1988a);
                }
                return c0900b;
            case 1:
                int i9 = i8 + 1;
                int m2344g0 = AbstractC1148q.m2344g0((List) obj);
                if (i9 > m2344g0) {
                    i9 = m2344g0;
                }
                ((C5130d0) obj2).m8390g(i9);
                return c0900b;
            case 2:
                ((InterfaceC5042c) obj).mo350c(Integer.valueOf(i8));
                ((InterfaceC5040a) obj2).mo15a();
                return c0900b;
            case 3:
                AbstractC6426z0.m10996v(i8, (InterfaceC5122Z) obj, (InterfaceC5122Z) obj2, null);
                return c0900b;
            case 4:
                AbstractC7635F.m13243x((C10207e) obj, null, null, new C6956G((C0966e) obj2, i8, null), 3);
                return c0900b;
            default:
                SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[i8];
                for (int i10 = 0; i10 < i8; i10++) {
                    serialDescriptorArr[i10] = AbstractC10108l.m16113P(((String) obj2) + '.' + ((C11620u) obj).f49200e[i10], C11145i.f47448i, new SerialDescriptor[0]);
                }
                return serialDescriptorArr;
        }
    }

    public /* synthetic */ C4140d0(int i8, Object obj, InterfaceC5122Z interfaceC5122Z, int i9) {
        this.f15319m = i9;
        this.f15320n = i8;
        this.f15321o = obj;
        this.f15322p = interfaceC5122Z;
    }

    public /* synthetic */ C4140d0(int i8, String str, C11620u c11620u) {
        this.f15319m = 5;
        this.f15320n = i8;
        this.f15322p = str;
        this.f15321o = c11620u;
    }

    public /* synthetic */ C4140d0(Object obj, int i8, Object obj2, int i9) {
        this.f15319m = i9;
        this.f15321o = obj;
        this.f15320n = i8;
        this.f15322p = obj2;
    }
}
