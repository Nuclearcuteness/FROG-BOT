package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import p355o5.C10351b;
import p381r5.AbstractC10793c;
import p381r5.C10792b;
import p381r5.InterfaceC10797g;

@Keep
/* loaded from: classes3.dex */
public class CctBackendFactory {
    public InterfaceC10797g create(AbstractC10793c abstractC10793c) {
        C10792b c10792b = (C10792b) abstractC10793c;
        return new C10351b(c10792b.f45962a, c10792b.f45963b, c10792b.f45964c);
    }
}
