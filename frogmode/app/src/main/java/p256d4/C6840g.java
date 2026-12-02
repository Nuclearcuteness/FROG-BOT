package p256d4;

import androidx.work.impl.WorkDatabase;
import p195W6.AbstractC5444k;

/* renamed from: d4.g */
/* loaded from: classes.dex */
public final class C6840g {

    /* renamed from: a */
    public final WorkDatabase f27380a;

    public C6840g(WorkDatabase workDatabase, int i8) {
        switch (i8) {
            case 1:
                this.f27380a = workDatabase;
                break;
            default:
                AbstractC5444k.m9028h(workDatabase, "workDatabase");
                this.f27380a = workDatabase;
                break;
        }
    }
}
