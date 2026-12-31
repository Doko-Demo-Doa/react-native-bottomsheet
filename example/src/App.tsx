import { useState } from 'react';
import { Platform, Pressable, StyleSheet, Text, View } from 'react-native';
import { StatusBar } from 'expo-status-bar';
import BottomSheet from 'react-native-bottomsheet';

const OPTIONS = ['Option 1', 'Option 2', 'Option 3', 'Cancel'];

export default function App() {
  const [result, setResult] = useState<string>('No option selected yet');

  const showLightSheet = () => {
    BottomSheet.showBottomSheetWithOptions(
      {
        options: OPTIONS,
        title: 'Demo Bottom Sheet',
        dark: false,
        cancelButtonIndex: 3,
      },
      (index) => {
        setResult(`Selected [${index}]: ${OPTIONS[index] ?? 'Unknown'}`);
      }
    );
  };

  const showDarkSheet = () => {
    BottomSheet.showBottomSheetWithOptions(
      {
        options: OPTIONS,
        title: 'Dark Bottom Sheet',
        dark: true,
        cancelButtonIndex: 3,
      },
      (index) => {
        setResult(`Selected (dark) [${index}]: ${OPTIONS[index] ?? 'Unknown'}`);
      }
    );
  };

  const showShareSheet = () => {
    BottomSheet.showShareBottomSheetWithOptions(
      {
        url: 'https://github.com/Doko-Demo-Doa/react-native-bottomsheet',
        subject: 'react-native-bottomsheet',
        message: 'Check out react-native-bottomsheet!',
      },
      (error) => {
        setResult(`Share error: ${error.message}`);
      },
      (completed, method) => {
        setResult(
          `Share completed: ${String(completed)}${method ? ` (${method})` : ''}`
        );
      }
    );
  };

  return (
    <View style={styles.container}>
      <StatusBar style="auto" />
      <Text style={styles.title}>RN BottomSheet Example</Text>
      <Text style={styles.subtitle}>Platform: {Platform.OS}</Text>
      <Text style={styles.result}>{result}</Text>

      <View style={styles.buttons}>
        <Pressable style={styles.button} onPress={showLightSheet}>
          <Text style={styles.buttonText}>Show Bottom Sheet (Light)</Text>
        </Pressable>

        <Pressable
          style={[styles.button, styles.buttonDark]}
          onPress={showDarkSheet}
        >
          <Text style={styles.buttonText}>Show Bottom Sheet (Dark)</Text>
        </Pressable>

        <Pressable
          style={[styles.button, styles.buttonSecondary]}
          onPress={showShareSheet}
        >
          <Text style={styles.buttonText}>Show Share Sheet</Text>
        </Pressable>
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    paddingHorizontal: 24,
    backgroundColor: '#fff',
  },
  title: {
    fontSize: 24,
    fontWeight: '700',
  },
  subtitle: {
    marginTop: 8,
    color: '#666',
  },
  result: {
    marginTop: 24,
    fontSize: 16,
    fontWeight: '500',
    textAlign: 'center',
  },
  buttons: {
    marginTop: 24,
    gap: 12,
    alignSelf: 'stretch',
  },
  button: {
    paddingVertical: 14,
    borderRadius: 10,
    alignItems: 'center',
    backgroundColor: '#2563eb',
  },
  buttonDark: {
    backgroundColor: '#1f2937',
  },
  buttonSecondary: {
    backgroundColor: '#059669',
  },
  buttonText: {
    color: '#fff',
    fontWeight: '600',
    fontSize: 15,
  },
});
