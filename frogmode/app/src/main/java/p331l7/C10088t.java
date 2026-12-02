package p331l7;

import java.util.concurrent.atomic.AtomicInteger;
import p041E6.C0900B;
import p050F6.AbstractC1145n;
import p050F6.C1122D;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5445l;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p313j7.C8947e;
import p313j7.C8954l;
import p313j7.InterfaceC8951i;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;
import p340m7.C10225w;

/* renamed from: l7.t */
/* loaded from: classes.dex */
public final class C10088t extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC8951i f43240q;

    /* renamed from: r */
    public byte[] f43241r;

    /* renamed from: s */
    public int f43242s;

    /* renamed from: t */
    public int f43243t;

    /* renamed from: u */
    public int f43244u;

    /* renamed from: v */
    public /* synthetic */ Object f43245v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC9517h[] f43246w;

    /* renamed from: x */
    public final /* synthetic */ AbstractC5445l f43247x;

    /* renamed from: y */
    public final /* synthetic */ AbstractC3103i f43248y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC9519i f43249z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C10088t(InterfaceC2717d interfaceC2717d, InterfaceC5040a interfaceC5040a, InterfaceC5045f interfaceC5045f, InterfaceC9519i interfaceC9519i, InterfaceC9517h[] interfaceC9517hArr) {
        super(2, interfaceC2717d);
        this.f43246w = interfaceC9517hArr;
        this.f43247x = (AbstractC5445l) interfaceC5040a;
        this.f43248y = (AbstractC3103i) interfaceC5045f;
        this.f43249z = interfaceC9519i;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10088t) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r3v0, types: [M6.i, V6.f] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        ?? r3 = this.f43248y;
        C10088t c10088t = new C10088t(interfaceC2717d, this.f43247x, r3, this.f43249z, this.f43246w);
        c10088t.f43245v = obj;
        return c10088t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00da, code lost:
    
        if (r9 != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00dc, code lost:
    
        r13 = (java.lang.Object[]) r20.f43247x.mo15a();
        r14 = r20.f43248y;
        r15 = r20.f43249z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e8, code lost:
    
        if (r13 != null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ea, code lost:
    
        r20.f43245v = r10;
        r20.f43240q = r11;
        r20.f43241r = r2;
        r20.f43242s = r9;
        r20.f43243t = r12;
        r20.f43244u = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00fa, code lost:
    
        if (r14.mo360e(r15, r10, r20) != r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00fd, code lost:
    
        p050F6.AbstractC1145n.m2269c0(0, 0, 14, r10, r13);
        r20.f43245v = r10;
        r20.f43240q = r11;
        r20.f43241r = r2;
        r20.f43242s = r9;
        r20.f43243t = r12;
        r20.f43244u = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0112, code lost:
    
        if (r14.mo360e(r15, r13, r20) != r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        if (r9 != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0114, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x00af, code lost:
    
        if (r13 == r1) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r14v2, types: [M6.i, V6.f] */
    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00fa -> B:8:0x009d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0112 -> B:7:0x0115). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int length;
        Object[] objArr;
        byte[] bArr;
        InterfaceC8951i interfaceC8951i;
        byte b8;
        Object obj2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43244u;
        C10225w c10225w = AbstractC10071c.f43197c;
        C0900B c0900b = C0900B.f3255a;
        byte b9 = 1;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f43245v;
            length = this.f43246w.length;
            if (length != 0) {
                objArr = new Object[length];
                AbstractC1145n.m2273g0(objArr, c10225w, 0, length);
                C8947e m6384a = AbstractC3488b.m6384a(length, 6, null);
                AtomicInteger atomicInteger = new AtomicInteger(length);
                for (int i9 = 0; i9 < length; i9++) {
                    AbstractC7635F.m13243x(interfaceC7631D, null, null, new C10087s(this.f43246w, i9, atomicInteger, m6384a, null), 3);
                }
                bArr = new byte[length];
                interfaceC8951i = m6384a;
                b8 = 0;
            }
            return c0900b;
        }
        if (i8 == 1) {
            ?? r22 = this.f43243t;
            length = this.f43242s;
            byte[] bArr2 = this.f43241r;
            interfaceC8951i = this.f43240q;
            Object[] objArr2 = (Object[]) this.f43245v;
            AbstractC4759u.m7881Y(obj);
            obj2 = ((C8954l) obj).f37516a;
            b8 = r22;
            bArr = bArr2;
            objArr = objArr2;
            C1122D c1122d = (C1122D) C8954l.m14951a(obj2);
            if (c1122d != null) {
                while (true) {
                    int i10 = c1122d.f3915a;
                    Object obj3 = objArr[i10];
                    objArr[i10] = c1122d.f3916b;
                    if (obj3 == c10225w) {
                        length--;
                    }
                    if (bArr[i10] != b8) {
                        bArr[i10] = b8;
                        c1122d = (C1122D) C8954l.m14951a(interfaceC8951i.mo14940p());
                        if (c1122d == null) {
                            break;
                        }
                    }
                }
            }
            return c0900b;
        }
        if (i8 == 2) {
            ?? r23 = this.f43243t;
            length = this.f43242s;
            byte[] bArr3 = this.f43241r;
            interfaceC8951i = this.f43240q;
            Object[] objArr3 = (Object[]) this.f43245v;
            AbstractC4759u.m7881Y(obj);
            b8 = r23;
            bArr = bArr3;
            objArr = objArr3;
        } else {
            if (i8 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r24 = this.f43243t;
            length = this.f43242s;
            byte[] bArr4 = this.f43241r;
            interfaceC8951i = this.f43240q;
            Object[] objArr4 = (Object[]) this.f43245v;
            AbstractC4759u.m7881Y(obj);
            b8 = r24;
            bArr = bArr4;
            objArr = objArr4;
            b9 = 1;
        }
        b8 = (byte) (b8 + b9);
        this.f43245v = objArr;
        this.f43240q = interfaceC8951i;
        this.f43241r = bArr;
        this.f43242s = length;
        this.f43243t = b8;
        this.f43244u = b9;
        obj2 = interfaceC8951i.mo14938n(this);
    }
}
