package p293h7;

import java.util.concurrent.CancellationException;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: h7.s */
/* loaded from: classes.dex */
public final class C7705s {

    /* renamed from: a */
    public final Object f31537a;

    /* renamed from: b */
    public final InterfaceC7687j f31538b;

    /* renamed from: c */
    public final InterfaceC5042c f31539c;

    /* renamed from: d */
    public final Object f31540d;

    /* renamed from: e */
    public final Throwable f31541e;

    public C7705s(Object obj, InterfaceC7687j interfaceC7687j, InterfaceC5042c interfaceC5042c, Object obj2, Throwable th) {
        this.f31537a = obj;
        this.f31538b = interfaceC7687j;
        this.f31539c = interfaceC5042c;
        this.f31540d = obj2;
        this.f31541e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    /* renamed from: a */
    public static C7705s m13319a(C7705s c7705s, InterfaceC7687j interfaceC7687j, CancellationException cancellationException, int i8) {
        Object obj = c7705s.f31537a;
        if ((i8 & 2) != 0) {
            interfaceC7687j = c7705s.f31538b;
        }
        InterfaceC7687j interfaceC7687j2 = interfaceC7687j;
        InterfaceC5042c interfaceC5042c = c7705s.f31539c;
        Object obj2 = c7705s.f31540d;
        CancellationException cancellationException2 = cancellationException;
        if ((i8 & 16) != 0) {
            cancellationException2 = c7705s.f31541e;
        }
        c7705s.getClass();
        return new C7705s(obj, interfaceC7687j2, interfaceC5042c, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7705s)) {
            return false;
        }
        C7705s c7705s = (C7705s) obj;
        return AbstractC5444k.m9023c(this.f31537a, c7705s.f31537a) && AbstractC5444k.m9023c(this.f31538b, c7705s.f31538b) && AbstractC5444k.m9023c(this.f31539c, c7705s.f31539c) && AbstractC5444k.m9023c(this.f31540d, c7705s.f31540d) && AbstractC5444k.m9023c(this.f31541e, c7705s.f31541e);
    }

    public final int hashCode() {
        Object obj = this.f31537a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC7687j interfaceC7687j = this.f31538b;
        int hashCode2 = (hashCode + (interfaceC7687j == null ? 0 : interfaceC7687j.hashCode())) * 31;
        InterfaceC5042c interfaceC5042c = this.f31539c;
        int hashCode3 = (hashCode2 + (interfaceC5042c == null ? 0 : interfaceC5042c.hashCode())) * 31;
        Object obj2 = this.f31540d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f31541e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f31537a + ", cancelHandler=" + this.f31538b + ", onCancellation=" + this.f31539c + ", idempotentResume=" + this.f31540d + ", cancelCause=" + this.f31541e + ')';
    }

    public /* synthetic */ C7705s(Object obj, InterfaceC7687j interfaceC7687j, InterfaceC5042c interfaceC5042c, CancellationException cancellationException, int i8) {
        this(obj, (i8 & 2) != 0 ? null : interfaceC7687j, (i8 & 4) != 0 ? null : interfaceC5042c, (Object) null, (i8 & 16) != 0 ? null : cancellationException);
    }
}
