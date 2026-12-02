package p055G2;

import android.content.Context;
import p038E3.C0767b;
import p172U1.C4689h;
import p172U1.C4693j;
import p172U1.C4726z0;
import p172U1.InterfaceC4645B0;
import p172U1.InterfaceC4649D0;
import p244c1.AbstractC6456k;
import p292h6.InterfaceC7622h;

/* renamed from: G2.z */
/* loaded from: classes3.dex */
public final class C1241z implements InterfaceC4645B0 {

    /* renamed from: a */
    public static final InterfaceC7622h f4302a = AbstractC6456k.m11134q(new C1240y(0));

    @Override // p172U1.InterfaceC4645B0
    /* renamed from: a */
    public final InterfaceC4649D0 mo2627a(Context context, C4693j c4693j, C4689h c4689h, boolean z8, C0767b c0767b) {
        try {
            Class cls = (Class) f4302a.get();
            Object newInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(newInstance, Boolean.FALSE);
            Object invoke = cls.getMethod("build", null).invoke(newInstance, null);
            invoke.getClass();
            return ((InterfaceC4645B0) invoke).mo2627a(context, c4693j, c4689h, z8, c0767b);
        } catch (Exception e3) {
            throw new C4726z0(e3);
        }
    }
}
