package p251d;

import java.util.ArrayList;
import java.util.concurrent.Executor;
import p017C.C0399L;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;

/* renamed from: d.v */
/* loaded from: classes3.dex */
public final class C6812v {

    /* renamed from: a */
    public final Object f27286a;

    /* renamed from: b */
    public boolean f27287b;

    /* renamed from: c */
    public final ArrayList f27288c;

    public C6812v(Executor executor, C0399L c0399l) {
        AbstractC5444k.m9028h(executor, "executor");
        this.f27286a = new Object();
        this.f27288c = new ArrayList();
    }

    /* renamed from: a */
    public final void m12135a() {
        synchronized (this.f27286a) {
            try {
                this.f27287b = true;
                ArrayList arrayList = this.f27288c;
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    ((InterfaceC5040a) obj).mo15a();
                }
                this.f27288c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final boolean m12136b() {
        boolean z8;
        synchronized (this.f27286a) {
            z8 = this.f27287b;
        }
        return z8;
    }
}
