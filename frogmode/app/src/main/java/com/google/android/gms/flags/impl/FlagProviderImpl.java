package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.util.DynamiteApi;
import p185V5.BinderC5038b;
import p185V5.InterfaceC5037a;
import p203X5.AbstractBinderC5666b;
import p212Y5.CallableC5777a;
import p300i5.AbstractC7972S3;

@DynamiteApi
/* loaded from: classes3.dex */
public class FlagProviderImpl extends AbstractBinderC5666b {

    /* renamed from: e */
    public boolean f26738e;

    /* renamed from: f */
    public SharedPreferences f26739f;

    public FlagProviderImpl() {
        attachInterface(this, "com.google.android.gms.flags.IFlagProvider");
        this.f26738e = false;
    }

    @Override // p203X5.InterfaceC5667c
    public boolean getBooleanFlagValue(String str, boolean z8, int i8) {
        if (!this.f26738e) {
            return z8;
        }
        SharedPreferences sharedPreferences = this.f26739f;
        Boolean valueOf = Boolean.valueOf(z8);
        try {
            valueOf = (Boolean) AbstractC7972S3.m13585P(new CallableC5777a(sharedPreferences, str, valueOf, 0));
        } catch (Exception e3) {
            String valueOf2 = String.valueOf(e3.getMessage());
            Log.w("FlagDataUtils", valueOf2.length() != 0 ? "Flag value not available, returning default: ".concat(valueOf2) : new String("Flag value not available, returning default: "));
        }
        return valueOf.booleanValue();
    }

    @Override // p203X5.InterfaceC5667c
    public int getIntFlagValue(String str, int i8, int i9) {
        if (!this.f26738e) {
            return i8;
        }
        SharedPreferences sharedPreferences = this.f26739f;
        Integer valueOf = Integer.valueOf(i8);
        try {
            valueOf = (Integer) AbstractC7972S3.m13585P(new CallableC5777a(sharedPreferences, str, valueOf, 1));
        } catch (Exception e3) {
            String valueOf2 = String.valueOf(e3.getMessage());
            Log.w("FlagDataUtils", valueOf2.length() != 0 ? "Flag value not available, returning default: ".concat(valueOf2) : new String("Flag value not available, returning default: "));
        }
        return valueOf.intValue();
    }

    @Override // p203X5.InterfaceC5667c
    public long getLongFlagValue(String str, long j8, int i8) {
        if (!this.f26738e) {
            return j8;
        }
        SharedPreferences sharedPreferences = this.f26739f;
        Long valueOf = Long.valueOf(j8);
        try {
            valueOf = (Long) AbstractC7972S3.m13585P(new CallableC5777a(sharedPreferences, str, valueOf, 2));
        } catch (Exception e3) {
            String valueOf2 = String.valueOf(e3.getMessage());
            Log.w("FlagDataUtils", valueOf2.length() != 0 ? "Flag value not available, returning default: ".concat(valueOf2) : new String("Flag value not available, returning default: "));
        }
        return valueOf.longValue();
    }

    @Override // p203X5.InterfaceC5667c
    public String getStringFlagValue(String str, String str2, int i8) {
        if (this.f26738e) {
            try {
                return (String) AbstractC7972S3.m13585P(new CallableC5777a(this.f26739f, str, str2, 3));
            } catch (Exception e3) {
                String valueOf = String.valueOf(e3.getMessage());
                Log.w("FlagDataUtils", valueOf.length() != 0 ? "Flag value not available, returning default: ".concat(valueOf) : new String("Flag value not available, returning default: "));
            }
        }
        return str2;
    }

    @Override // p203X5.InterfaceC5667c
    public void init(InterfaceC5037a interfaceC5037a) {
        Context context = (Context) BinderC5038b.m8219R1(interfaceC5037a);
        if (this.f26738e) {
            return;
        }
        try {
            this.f26739f = AbstractC7972S3.m13584O(context.createPackageContext("com.google.android.gms", 0));
            this.f26738e = true;
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Exception e3) {
            String valueOf = String.valueOf(e3.getMessage());
            Log.w("FlagProviderImpl", valueOf.length() != 0 ? "Could not retrieve sdk flags, continuing with defaults: ".concat(valueOf) : new String("Could not retrieve sdk flags, continuing with defaults: "));
        }
    }
}
