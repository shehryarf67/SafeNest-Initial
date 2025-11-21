package sn.safenest.service;

import sn.safenest.repo.*;

public class ServiceRegistry {

    private static final UserRepository userRepository = new InMemoryUserRepository();
    private static final DeviceRepository deviceRepository = new InMemoryDeviceRepository();
    private static final AlertRepository alertRepository = new InMemoryAlertRepository();

    private static final AuthService authService = new AuthServiceImpl(userRepository);
    private static final DeviceService deviceService = new DeviceServiceImpl(deviceRepository);
    private static final AlertService alertService = new AlertServiceImpl(alertRepository);

    // NEW:
    private static final SystemStatusService systemStatusService = new SystemStatusServiceImpl();

    public static AuthService getAuthService() {
        return authService;
    }

    public static UserRepository getUserRepository() {
        return userRepository;
    }

    public static DeviceService getDeviceService() {
        return deviceService;
    }

    public static AlertService getAlertService() {
        return alertService;
    }

    public static SystemStatusService getSystemStatusService() {
        return systemStatusService;
    }
}
