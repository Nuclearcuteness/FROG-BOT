package p009B0;

import p062H0.EnumC1413v0;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p324l0.C9552c;
import p395t2.AbstractC10980c;

/* renamed from: B0.o */
/* loaded from: classes3.dex */
public final class C0298o extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f965n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0298o(int i8, Object obj) {
        super(1);
        this.f965n = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f965n) {
            case 0:
                ((C0299p) obj).getClass();
                return Boolean.TRUE;
            case 1:
                throw AbstractC10980c.m17931m(obj);
            default:
                C9552c c9552c = (C9552c) obj;
                if (!c9552c.f31625m.f31637y) {
                    return EnumC1413v0.f4927n;
                }
                c9552c.f40266z = null;
                return EnumC1413v0.f4926m;
        }
    }
}
