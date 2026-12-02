package p443z1;

import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.C5453t;
import p195W6.C5457x;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: z1.l */
/* loaded from: classes.dex */
public final class C12344l {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC10723a f52126a;

    /* renamed from: b */
    public final /* synthetic */ C5453t f52127b;

    /* renamed from: c */
    public final /* synthetic */ C5457x f52128c;

    /* renamed from: d */
    public final /* synthetic */ C12309L f52129d;

    public C12344l(InterfaceC10723a interfaceC10723a, C5453t c5453t, C5457x c5457x, C12309L c12309l) {
        this.f52126a = interfaceC10723a;
        this.f52127b = c5453t;
        this.f52128c = c5457x;
        this.f52129d = c12309l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:27:0x0050, B:28:0x00ae, B:30:0x00b6), top: B:26:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096 A[Catch: all -> 0x00d6, TRY_LEAVE, TryCatch #1 {all -> 0x00d6, blocks: (B:40:0x0092, B:42:0x0096, B:45:0x00d9, B:46:0x00e0), top: B:39:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d9 A[Catch: all -> 0x00d6, TRY_ENTER, TryCatch #1 {all -> 0x00d6, blocks: (B:40:0x0092, B:42:0x0096, B:45:0x00d9, B:46:0x00e0), top: B:39:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r7v2, types: [q7.a] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19571a(C12337h c12337h, AbstractC3097c abstractC3097c) {
        C12343k c12343k;
        int i8;
        C12309L c12309l;
        C10725c c10725c;
        C5453t c5453t;
        C5457x c5457x;
        InterfaceC5044e interfaceC5044e;
        InterfaceC10723a interfaceC10723a;
        InterfaceC10723a interfaceC10723a2;
        C12309L c12309l2;
        Object obj;
        C5457x c5457x2;
        try {
            if (abstractC3097c instanceof C12343k) {
                c12343k = (C12343k) abstractC3097c;
                int i9 = c12343k.f52125w;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c12343k.f52125w = i9 - Integer.MIN_VALUE;
                    Object obj2 = c12343k.f52123u;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c12343k.f52125w;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj2);
                        c12343k.f52118p = c12337h;
                        InterfaceC10723a interfaceC10723a3 = this.f52126a;
                        c12343k.f52119q = interfaceC10723a3;
                        C5453t c5453t2 = this.f52127b;
                        c12343k.f52120r = c5453t2;
                        C5457x c5457x3 = this.f52128c;
                        c12343k.f52121s = c5457x3;
                        c12309l = this.f52129d;
                        c12343k.f52122t = c12309l;
                        c12343k.f52125w = 1;
                        c10725c = (C10725c) interfaceC10723a3;
                        if (c10725c.m17199d(c12343k) != enumC2975a) {
                            c5453t = c5453t2;
                            c5457x = c5457x3;
                            interfaceC5044e = c12337h;
                        }
                        return enumC2975a;
                    }
                    if (i8 != 1) {
                        if (i8 != 2) {
                            if (i8 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj = c12343k.f52120r;
                            c5457x2 = (C5457x) c12343k.f52119q;
                            interfaceC10723a = (InterfaceC10723a) c12343k.f52118p;
                            try {
                                AbstractC4759u.m7881Y(obj2);
                                c5457x2.f22113m = obj;
                                c5457x = c5457x2;
                                Object obj3 = c5457x.f22113m;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return obj3;
                            } catch (Throwable th) {
                                th = th;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                throw th;
                            }
                        }
                        c12309l2 = (C12309L) c12343k.f52120r;
                        c5457x = (C5457x) c12343k.f52119q;
                        interfaceC10723a2 = (InterfaceC10723a) c12343k.f52118p;
                        try {
                            AbstractC4759u.m7881Y(obj2);
                            if (!AbstractC5444k.m9023c(obj2, c5457x.f22113m)) {
                                interfaceC10723a = interfaceC10723a2;
                                Object obj32 = c5457x.f22113m;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return obj32;
                            }
                            c12343k.f52118p = interfaceC10723a2;
                            c12343k.f52119q = c5457x;
                            c12343k.f52120r = obj2;
                            c12343k.f52125w = 3;
                            if (c12309l2.m19558j(obj2, false, c12343k) != enumC2975a) {
                                obj = obj2;
                                c5457x2 = c5457x;
                                interfaceC10723a = interfaceC10723a2;
                                c5457x2.f22113m = obj;
                                c5457x = c5457x2;
                                Object obj322 = c5457x.f22113m;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return obj322;
                            }
                            return enumC2975a;
                        } catch (Throwable th2) {
                            th = th2;
                            interfaceC10723a = interfaceC10723a2;
                            ((C10725c) interfaceC10723a).m17201f(null);
                            throw th;
                        }
                    }
                    C12309L c12309l3 = c12343k.f52122t;
                    c5457x = c12343k.f52121s;
                    c5453t = (C5453t) c12343k.f52120r;
                    ?? r72 = (InterfaceC10723a) c12343k.f52119q;
                    InterfaceC5044e interfaceC5044e2 = (InterfaceC5044e) c12343k.f52118p;
                    AbstractC4759u.m7881Y(obj2);
                    c12309l = c12309l3;
                    interfaceC5044e = interfaceC5044e2;
                    c10725c = r72;
                    if (!c5453t.f22109m) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = c5457x.f22113m;
                    c12343k.f52118p = c10725c;
                    c12343k.f52119q = c5457x;
                    c12343k.f52120r = c12309l;
                    c12343k.f52121s = null;
                    c12343k.f52122t = null;
                    c12343k.f52125w = 2;
                    Object mo3i = interfaceC5044e.mo3i(obj4, c12343k);
                    if (mo3i != enumC2975a) {
                        interfaceC10723a2 = c10725c;
                        obj2 = mo3i;
                        c12309l2 = c12309l;
                        if (!AbstractC5444k.m9023c(obj2, c5457x.f22113m)) {
                        }
                    }
                    return enumC2975a;
                }
            }
            if (!c5453t.f22109m) {
            }
        } catch (Throwable th3) {
            th = th3;
            interfaceC10723a = c10725c;
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
        c12343k = new C12343k(this, abstractC3097c);
        Object obj22 = c12343k.f52123u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12343k.f52125w;
        if (i8 != 0) {
        }
    }
}
