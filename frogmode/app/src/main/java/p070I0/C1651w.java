package p070I0;

import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p333m0.AbstractC10102f;
import p342n0.C10263v;

/* renamed from: I0.w */
/* loaded from: classes.dex */
public final class C1651w extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f5720n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1651w(int i8) {
        super(1);
        this.f5720n = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Boolean m16075w0 = AbstractC10102f.m16075w0((C10263v) obj, this.f5720n);
        return Boolean.valueOf(m16075w0 != null ? m16075w0.booleanValue() : false);
    }
}
