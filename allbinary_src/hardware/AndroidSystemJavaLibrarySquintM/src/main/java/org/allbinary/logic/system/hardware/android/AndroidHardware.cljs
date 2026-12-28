;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.logic.system.hardware.android

(ns AndroidHardware (:require-macros [JR]))

(JR/register 'AndroidHardware nil '[HardwareInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :componentInterfaceVector nil)
  (JR/fdefault this :PROC_BUS_INPUT_DIRECTORY nil)
  (JR/fdefault this :DEVICES nil)
  (JR/fdefault this :MINHARDWARE 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :componentInterfaceVector (BasicArrayListD/jnew_0))
    (JR/fset this :PROC_BUS_INPUT_DIRECTORY "/proc/bus/input/")
    (JR/fset this :DEVICES (str (JR/s (JR/fget this :PROC_BUS_INPUT_DIRECTORY)) (JR/s "devices/")))
    (JR/fset this :MINHARDWARE 3)
  this)

    
(defn jinit_0 [this]
  (let [ l_size (volatile! nil)]
    nil (jinitfields this)
        (AndroidHardware/jm_init_1 this (JR/fget this :DEVICES))
        (vreset! l_size (JR/invoke (JR/fget this :componentInterfaceVector) :jm_size_0))
        (if (< @l_size (JR/fget this :MINHARDWARE))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Not Enough Data For A Valid License On Linux")))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AndroidHardware)] (jinit_0 o) o))

    
(defn jm_init_1 [this p_filePath]
  (let [ l_filePath p_filePath l_lineNumberReader (volatile! nil) l_e (volatile! nil)]
        (vreset! l_lineNumberReader (JR/sget 'NullCloseable "NULL_CLOSEABLE"))
        (try (do
            (vreset! l_lineNumberReader (AndroidHardware/jm_get_1 this l_filePath)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Hardware Data: ") (JR/s (JR/to-string-of this))) this (JR/fget (JR/fget this :commonStrings) :INIT) @l_e)
            (JR/jthrow @l_e)) :else (throw jt))))
            (finally
            (if (some? @l_lineNumberReader)
                (do
                (JR/invoke @l_lineNumberReader :jm_close_0)))))))
(JR/signature 'AndroidHardware :jm_init_1 "Ljava/lang/String;" 'jm_init_1)

    
(defn jm_get_1 [this p_filePath]
  (let [ l_filePath p_filePath l_pciFile (volatile! nil) l_lineNumberReader (volatile! nil) l_nextLine (volatile! nil)]
        (JR/fset this :componentInterfaceVector (BasicArrayListD/jnew_0))
        (vreset! l_pciFile (JR/jvm-new java.io.FileReader l_filePath))
        (vreset! l_lineNumberReader (JR/jvm-new java.io.LineNumberReader @l_pciFile))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "File Found" this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (vreset! l_nextLine (JR/invoke @l_lineNumberReader :jm_readLine_0))
        (JR/jwhile false false (some? @l_nextLine)
            (vreset! l_nextLine (JR/invoke @l_lineNumberReader :jm_readLine_0))
            (if (some? @l_nextLine)
                (do
                (JR/invoke (JR/fget this :componentInterfaceVector) :jm_add_1 (UnknownHardware/jnew_1 @l_nextLine)))))
        @l_lineNumberReader))
(JR/signature 'AndroidHardware :jm_get_1 "Ljava/lang/String;" 'jm_get_1)

    
(defn jm_getComponent_1 [this p_index]
  (let [ l_index p_index]
        (JR/invoke (JR/fget this :componentInterfaceVector) :jm_get_1 l_index)))
(JR/signature 'AndroidHardware :jm_getComponent_1 "I" 'jm_getComponent_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuilder (volatile! nil) l_size (volatile! nil) l_componentInterface (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuilder (StringMaker/jnew_0))
        (vreset! l_size (JR/invoke (JR/fget this :componentInterfaceVector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_componentInterface (JR/invoke (JR/fget this :componentInterfaceVector) :jm_get_1 @l_index))
            (JR/invoke @l_stringBuilder :jm_append_1 (JR/to-string-of @l_componentInterface))
            (JR/invoke @l_stringBuilder :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))))
        (JR/to-string-of @l_stringBuilder)))

    
(defn jm_compareTo_1 [this p_hardwareInterface]
  (let [ l_hardwareInterface p_hardwareInterface]
        true))
(JR/signature 'AndroidHardware :jm_compareTo_1 "Lorg/allbinary/logic/system/hardware/HardwareInterface;" 'jm_compareTo_1)

    
(defn jm_difference_1 [this p_hardwareInterface]
  (let [ l_hardwareInterface p_hardwareInterface]
        (JR/fget (JR/scall 'StdUtil :jm_getInstance_0) :NULL_TABLE)))
(JR/signature 'AndroidHardware :jm_difference_1 "Lorg/allbinary/logic/system/hardware/HardwareInterface;" 'jm_difference_1)



