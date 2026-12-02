package p320k5;

import com.anilili.data.model.StreamItem;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p304j$.util.concurrent.ConcurrentHashMap;
import p313j7.C8947e;
import p449z7.C12470D;

/* renamed from: k5.o7 */
/* loaded from: classes3.dex */
public final class C9373o7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C8947e f39549q;

    /* renamed from: r */
    public int f39550r;

    /* renamed from: s */
    public final /* synthetic */ Object f39551s;

    /* renamed from: t */
    public final /* synthetic */ AtomicInteger f39552t;

    /* renamed from: u */
    public final /* synthetic */ C8947e f39553u;

    /* renamed from: v */
    public final /* synthetic */ LinkedHashMap f39554v;

    /* renamed from: w */
    public final /* synthetic */ C12470D f39555w;

    /* renamed from: x */
    public final /* synthetic */ ConcurrentHashMap.KeySetView f39556x;

    /* renamed from: y */
    public final /* synthetic */ Set f39557y;

    /* renamed from: z */
    public final /* synthetic */ C0911j f39558z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9373o7(List list, AtomicInteger atomicInteger, C8947e c8947e, LinkedHashMap linkedHashMap, C12470D c12470d, ConcurrentHashMap.KeySetView keySetView, Set set, C0911j c0911j, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39551s = list;
        this.f39552t = atomicInteger;
        this.f39553u = c8947e;
        this.f39554v = linkedHashMap;
        this.f39555w = c12470d;
        this.f39556x = keySetView;
        this.f39557y = set;
        this.f39558z = c0911j;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9373o7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9373o7(this.f39551s, this.f39552t, this.f39553u, this.f39554v, this.f39555w, this.f39556x, this.f39557y, this.f39558z, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        if (r11 == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0065, code lost:
    
        if (r1.mo14928a(r10, r11) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0067, code lost:
    
        return r0;
     */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0065 -> B:6:0x0023). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C9373o7 c9373o7;
        C8947e c8947e;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39550r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
        } else if (i8 == 1) {
            c8947e = this.f39549q;
            AbstractC4759u.m7881Y(obj);
            c9373o7 = this;
            c9373o7.f39549q = null;
            c9373o7.f39550r = 2;
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        StreamItem streamItem = (StreamItem) AbstractC1147p.m2302N0(this.f39552t.getAndIncrement(), this.f39551s);
        if (streamItem == null) {
            return C0900B.f3255a;
        }
        C9230a2 c9230a2 = (C9230a2) AbstractC1125G.m2222a0(streamItem.getUrl(), this.f39554v);
        ConcurrentHashMap.KeySetView keySetView = this.f39556x;
        AbstractC5444k.m9025e(keySetView);
        c8947e = this.f39553u;
        this.f39549q = c8947e;
        this.f39550r = 1;
        c9373o7 = this;
        obj = AbstractC9391q7.m15617a(c9230a2, this.f39555w, keySetView, this.f39557y, this.f39558z, c9373o7);
    }
}
