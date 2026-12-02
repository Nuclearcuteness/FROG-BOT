package p291h5;

import android.view.KeyEvent;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: h5.i */
/* loaded from: classes3.dex */
public final class C7604i implements InterfaceC5042c {

    /* renamed from: m */
    public static final C7604i f31387m = new C7604i();

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        KeyEvent keyEvent = ((C12294b) obj).f51955a;
        AbstractC5444k.m9028h(keyEvent, "event");
        return Boolean.valueOf(C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51930c) || C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51931d));
    }
}
