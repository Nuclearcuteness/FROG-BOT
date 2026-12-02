package p047F3;

import androidx.work.impl.WorkDatabase_Impl;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p247c4.C6494c;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7719z;
import p293h7.InterfaceC7631D;
import p313j7.C8947e;
import p322k7.AbstractC9502Z;
import p322k7.InterfaceC9519i;

/* renamed from: F3.c */
/* loaded from: classes.dex */
public final class C1064c extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f3752q;

    /* renamed from: r */
    public /* synthetic */ Object f3753r;

    /* renamed from: s */
    public final /* synthetic */ boolean f3754s;

    /* renamed from: t */
    public final /* synthetic */ WorkDatabase_Impl f3755t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC9519i f3756u;

    /* renamed from: v */
    public final /* synthetic */ String[] f3757v;

    /* renamed from: w */
    public final /* synthetic */ Callable f3758w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1064c(boolean z8, WorkDatabase_Impl workDatabase_Impl, InterfaceC9519i interfaceC9519i, String[] strArr, Callable callable, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f3754s = z8;
        this.f3755t = workDatabase_Impl;
        this.f3756u = interfaceC9519i;
        this.f3757v = strArr;
        this.f3758w = callable;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1064c) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        String[] strArr = this.f3757v;
        Callable callable = this.f3758w;
        C1064c c1064c = new C1064c(this.f3754s, this.f3755t, this.f3756u, strArr, callable, interfaceC2717d);
        c1064c.f3753r = obj;
        return c1064c;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        AbstractC7719z abstractC7719z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f3752q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f3753r;
        C8947e m6384a = AbstractC3488b.m6384a(-1, 6, null);
        C6494c c6494c = new C6494c(this.f3757v, m6384a);
        m6384a.mo14943s(c0900b);
        if (interfaceC7631D.mo3532l().mo3363z(AbstractC1082u.f3833m) != null) {
            throw new ClassCastException();
        }
        WorkDatabase_Impl workDatabase_Impl = this.f3755t;
        boolean z8 = this.f3754s;
        Map map = workDatabase_Impl.f25408k;
        if (z8) {
            Object obj2 = map.get("TransactionDispatcher");
            if (obj2 == null) {
                ExecutorC1083v executorC1083v = workDatabase_Impl.f25400c;
                if (executorC1083v == null) {
                    AbstractC5444k.m9032l("internalTransactionExecutor");
                    throw null;
                }
                obj2 = AbstractC7635F.m13235p(executorC1083v);
                map.put("TransactionDispatcher", obj2);
            }
            abstractC7719z = (AbstractC7719z) obj2;
        } else {
            Object obj3 = map.get("QueryDispatcher");
            if (obj3 == null) {
                Executor executor = workDatabase_Impl.f25399b;
                if (executor == null) {
                    AbstractC5444k.m9032l("internalQueryExecutor");
                    throw null;
                }
                obj3 = AbstractC7635F.m13235p(executor);
                map.put("QueryDispatcher", obj3);
            }
            abstractC7719z = (AbstractC7719z) obj3;
        }
        AbstractC7719z abstractC7719z2 = abstractC7719z;
        C8947e m6384a2 = AbstractC3488b.m6384a(0, 7, null);
        AbstractC7635F.m13243x(interfaceC7631D, abstractC7719z2, null, new C1063b(workDatabase_Impl, c6494c, m6384a, this.f3758w, m6384a2, null), 2);
        this.f3752q = 1;
        Object m15755i = AbstractC9502Z.m15755i(this.f3756u, m6384a2, true, this);
        if (m15755i != enumC2975a) {
            m15755i = c0900b;
        }
        return m15755i == enumC2975a ? enumC2975a : c0900b;
    }
}
