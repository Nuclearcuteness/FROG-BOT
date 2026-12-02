package p322k7;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p195W6.AbstractC5444k;
import p293h7.C7691l;
import p313j7.EnumC8943a;
import p331l7.AbstractC10070b;
import p331l7.AbstractC10071c;
import p331l7.AbstractC10072d;
import p331l7.InterfaceC10091w;
import p340m7.C10225w;

/* renamed from: k7.m0 */
/* loaded from: classes.dex */
public final class C9528m0 extends AbstractC10070b implements InterfaceC9495S, InterfaceC9517h, InterfaceC10091w {

    /* renamed from: r */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f40143r = AtomicReferenceFieldUpdater.newUpdater(C9528m0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: q */
    public int f40144q;

    public C9528m0(Object obj) {
        this._state$volatile = obj;
    }

    @Override // p331l7.InterfaceC10091w
    /* renamed from: a */
    public final InterfaceC9517h mo15729a(InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        return (((i8 < 0 || i8 >= 2) && i8 != -2) || enumC8943a != EnumC8943a.f37469n) ? AbstractC9502Z.m15761o(this, interfaceC2723j, i8, enumC8943a) : this;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0086 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:13:0x0039, B:15:0x007e, B:17:0x0086, B:20:0x008d, B:21:0x0091, B:25:0x0094, B:27:0x00b5, B:30:0x00c5, B:31:0x00df, B:37:0x00f1, B:33:0x00e8, B:36:0x00ee, B:46:0x009a, B:49:0x00a1, B:57:0x0053, B:59:0x005d, B:60:0x006e), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c5 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:13:0x0039, B:15:0x007e, B:17:0x0086, B:20:0x008d, B:21:0x0091, B:25:0x0094, B:27:0x00b5, B:30:0x00c5, B:31:0x00df, B:37:0x00f1, B:33:0x00e8, B:36:0x00ee, B:46:0x009a, B:49:0x00a1, B:57:0x0053, B:59:0x005d, B:60:0x006e), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00c4 -> B:15:0x007e). Please report as a decompilation issue!!! */
    @Override // p322k7.InterfaceC9517h
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object mo5838b(p322k7.InterfaceC9519i r17, p093K6.InterfaceC2717d r18) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p322k7.C9528m0.mo5838b(k7.i, K6.d):java.lang.Object");
    }

    @Override // p331l7.AbstractC10070b
    /* renamed from: d */
    public final AbstractC10072d mo15731d() {
        return new C9530n0();
    }

    @Override // p331l7.AbstractC10070b
    /* renamed from: e */
    public final AbstractC10072d[] mo15732e() {
        return new C9530n0[2];
    }

    @Override // p322k7.InterfaceC9524k0
    public final Object getValue() {
        C10225w c10225w = AbstractC10071c.f43196b;
        Object obj = f40143r.get(this);
        if (obj == c10225w) {
            return null;
        }
        return obj;
    }

    /* renamed from: h */
    public final boolean m15771h(Object obj, Object obj2) {
        C10225w c10225w = AbstractC10071c.f43196b;
        if (obj == null) {
            obj = c10225w;
        }
        if (obj2 == null) {
            obj2 = c10225w;
        }
        return m15773k(obj, obj2);
    }

    /* renamed from: i */
    public final void m15772i(Object obj) {
        if (obj == null) {
            obj = AbstractC10071c.f43196b;
        }
        m15773k(null, obj);
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        m15772i(obj);
        return C0900B.f3255a;
    }

    /* renamed from: k */
    public final boolean m15773k(Object obj, Object obj2) {
        int i8;
        AbstractC10072d[] abstractC10072dArr;
        C10225w c10225w;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f40143r;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !AbstractC5444k.m9023c(obj3, obj)) {
                return false;
            }
            if (AbstractC5444k.m9023c(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i9 = this.f40144q;
            if ((i9 & 1) != 0) {
                this.f40144q = i9 + 2;
                return true;
            }
            int i10 = i9 + 1;
            this.f40144q = i10;
            AbstractC10072d[] abstractC10072dArr2 = this.f43191m;
            while (true) {
                C9530n0[] c9530n0Arr = (C9530n0[]) abstractC10072dArr2;
                if (c9530n0Arr != null) {
                    for (C9530n0 c9530n0 : c9530n0Arr) {
                        if (c9530n0 != null) {
                            AtomicReference atomicReference = c9530n0.f40150a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (c10225w = AbstractC9502Z.f40086c)) {
                                    C10225w c10225w2 = AbstractC9502Z.f40085b;
                                    if (obj4 != c10225w2) {
                                        while (!atomicReference.compareAndSet(obj4, c10225w2)) {
                                            if (atomicReference.get() != obj4) {
                                                break;
                                            }
                                        }
                                        ((C7691l) obj4).mo623k(C0900B.f3255a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj4, c10225w)) {
                                        if (atomicReference.get() != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i8 = this.f40144q;
                    if (i8 == i10) {
                        this.f40144q = i10 + 1;
                        return true;
                    }
                    abstractC10072dArr = this.f43191m;
                }
                abstractC10072dArr2 = abstractC10072dArr;
                i10 = i8;
            }
        }
    }
}
