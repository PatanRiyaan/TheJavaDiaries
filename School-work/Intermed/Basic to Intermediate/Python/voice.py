#pip3 install sounddevice
#sounddevice: module provides functions to play and record NumPy arrays containing audio signals
#Step 2: pip install wavio
#step 3: pip install scipy
#step 4: import libraries
import sounddevice as sd 
from scipy.io.wavfile import write
import wavio as wv

#Sampling frequnecy of the audio: 44100 or 48000 fps and teh second is recording duration
freq = 44100
duration = 5
recording=0
# now we are ready to start the recorder. It will create a NumPy array of the recorded audio
try:
    recording = sd.rec(int(duration * freq), samplerate=freq, channels=2)
    sd.wait()  # Wait until recording is finished
except Exception as e:
    print(f"An error occurred: {e}")

#record audio for the given number of seconds
#sd.wait()

#Now we are done wth recording the audio. So, let's save it.

#to save the audio file, we can either use scipy or wavio module

#1. Using scipy
#this will cnvert the NumPy array to an audio
#file with the given sampling frequency
write("recording_sjbhs.wav", freq, recording) 
wv.write("recording1.wav", recording, freq, sampwidth = 2)