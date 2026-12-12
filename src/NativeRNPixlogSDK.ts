import type { TurboModule } from 'react-native'
import { TurboModuleRegistry } from 'react-native'

export interface Spec extends TurboModule {
  greeting(name: string): string;
  push(screenName: string, data: Object | null): void;
  pop(): void;
}

export default TurboModuleRegistry.getEnforcing<Spec>('RNPixlogSDK')