package co.edu.sena.adso.stocktech_backend.tenant;

public final class TenantContext {

  private static final ThreadLocal<Long> ACTUAL = new ThreadLocal<>();

  private TenantContext() {}

  public static void setTenantId(Long tenantId) {
    ACTUAL.set(tenantId);
  }

  public static Long getTenantId() {
    return ACTUAL.get();
  }

  public static void clear() {
    ACTUAL.remove();
  }

}
