package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.InterfaceC6230w;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p028D1.C0539k;
import p028D1.C0540l;
import p028D1.C0543o;
import p028D1.C0552x;
import p106M1.AbstractC2997b;
import p108M3.C3000a;
import p108M3.InterfaceC3001b;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC3001b {
    @Override // p108M3.InterfaceC3001b
    /* renamed from: a */
    public final List mo5295a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p108M3.InterfaceC3001b
    /* renamed from: b */
    public final Object mo5296b(Context context) {
        C0552x c0552x = new C0552x(new C0543o(context, 0));
        c0552x.f1937b = 1;
        if (C0539k.f1894k == null) {
            synchronized (C0539k.f1893j) {
                try {
                    if (C0539k.f1894k == null) {
                        C0539k.f1894k = new C0539k(c0552x);
                    }
                } finally {
                }
            }
        }
        m10556c(context);
        return Boolean.TRUE;
    }

    /* renamed from: c */
    public final void m10556c(Context context) {
        Object obj;
        C3000a m5292c = C3000a.m5292c(context);
        m5292c.getClass();
        synchronized (C3000a.f10830e) {
            try {
                obj = m5292c.f10831a.get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = m5292c.m5294b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC2997b mo3697h = ((InterfaceC6230w) obj).mo3697h();
        mo3697h.mo5282a(new C0540l(this, mo3697h));
    }
}
