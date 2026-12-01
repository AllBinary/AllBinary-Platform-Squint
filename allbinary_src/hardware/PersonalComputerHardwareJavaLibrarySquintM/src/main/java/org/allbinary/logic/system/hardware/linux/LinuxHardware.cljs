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
;; package org.allbinary.logic.system.hardware.linux

(ns LinuxHardware (:require-macros [JR]))

(JR/register 'LinuxHardware nil '[HardwareInterface])

(def jsv_PCIFILE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_PCIFILE [] (JR/ensure-init jclinit-state jclinit) @jsv_PCIFILE)
(defn jstatic_set_PCIFILE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PCIFILE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_PCIFILE "/proc/pci")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :componentInterfaceVector nil)
  (JR/fdefault this :videoInterfaceVector nil)
  (JR/fdefault this :hardDriveControllerInterfaceVector nil)
  (JR/fdefault this :cpuInterfaceVector nil)
  (JR/fdefault this :usbInterfaceVector nil)
  (JR/fdefault this :ethernetInterfaceVector nil)
  (JR/fdefault this :multimediaInterfaceVector nil)
  (JR/fdefault this :fireWireInterfaceVector nil)
  (JR/fdefault this :bridgeInterfaceVector nil)
  (JR/fdefault this :hardDriveInterfaceVector nil)
  (JR/fdefault this :macInterfaceVector nil)
  (JR/fdefault this :monitorInterfaceVector nil)
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :MINHARDWARE 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :NAME "Linux Hardware Profile")
    (JR/fset this :MINHARDWARE 5)
  this)

    
(defn jinit_1 [this p_path]
  (let [ l_path (volatile! p_path)]
    nil (jinitfields this)
        (JR/invoke this :jm_init_1 @l_path))
  this)

(defn jnew_1 [p_path ]
  (let [o (JR/alloc 'LinuxHardware)] (jinit_1 o p_path) o))

    
(defn jinit_0 [this]
  (let [ l_cpu (volatile! nil)]
    nil (jinitfields this)
        (JR/invoke this :jm_init_1 (LinuxHardware/jstatic_PCIFILE))
        (if (< (JR/invoke (JR/fget this :componentInterfaceVector) :jm_size_0) (JR/fget this :MINHARDWARE))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Not Enough Data For A Valid License On Linux"))))
        (vreset! l_cpu (Cpu/jnew_0))
        (if (some? @l_cpu)
            (do
            (JR/invoke (JR/fget this :cpuInterfaceVector) :jm_add_1 @l_cpu)
            (JR/invoke (JR/fget this :componentInterfaceVector) :jm_add_1 @l_cpu)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OS))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Hardware Data: ") (JR/s (JR/to-string-of this))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'LinuxHardware)] (jinit_0 o) o))

    
(defn jm_init_1 [this p_filePath]
  (let [ l_filePath (volatile! p_filePath) l_lineNumberReader (volatile! nil) l_e (volatile! nil)]
        (vreset! l_lineNumberReader nil)
        (try (do
            (JR/invoke this :jm_init_2 @l_lineNumberReader @l_filePath))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Hardware Data: ") (JR/s (JR/to-string-of this))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'LinuxHardware :jm_init_1 "Ljava/lang/String;" 'jm_init_1)

    
(defn jm_init_2 [this p_lineNumberReader p_filePath]
  (let [ l_lineNumberReader (volatile! p_lineNumberReader) l_filePath (volatile! p_filePath) l_pciFile (volatile! nil) l_fileVector (volatile! nil) l_file (volatile! nil) l_nextLine (volatile! nil) l_componentData (volatile! nil) l_componentType (volatile! nil) l_componentInterface (volatile! nil)]
        (try (do
            (JR/fset this :componentInterfaceVector (BasicArrayListD/jnew_0))
            (JR/fset this :videoInterfaceVector (BasicArrayListD/jnew_0))
            (JR/fset this :hardDriveControllerInterfaceVector (BasicArrayListD/jnew_0))
            (JR/fset this :cpuInterfaceVector (BasicArrayListD/jnew_0))
            (JR/fset this :usbInterfaceVector (BasicArrayListD/jnew_0))
            (JR/fset this :ethernetInterfaceVector (BasicArrayListD/jnew_0))
            (JR/fset this :multimediaInterfaceVector (BasicArrayListD/jnew_0))
            (JR/fset this :fireWireInterfaceVector (BasicArrayListD/jnew_0))
            (JR/fset this :bridgeInterfaceVector (BasicArrayListD/jnew_0))
            (JR/fset this :hardDriveInterfaceVector (BasicArrayListD/jnew_0))
            (JR/fset this :macInterfaceVector (BasicArrayListD/jnew_0))
            (JR/fset this :monitorInterfaceVector (BasicArrayListD/jnew_0))
            (vreset! l_pciFile (JR/jvm-new java.io.FileReader @l_filePath))
            (vreset! l_lineNumberReader (JR/jvm-new java.io.LineNumberReader @l_pciFile))
            (if (nil? @l_lineNumberReader)
                (do
                (vreset! l_fileVector (JR/invoke (JR/scall 'SubDirectory :jm_getInstance_0) :jm_search_2 @l_filePath (JR/scall 'AbFile :jm_createAbFile_1 (JR/fget (JR/scall 'FilePathData :jm_getInstance_0) :PATH_START))))
                (if (not (JR/invoke @l_fileVector :jm_isEmpty_0))
                    (do
                    (vreset! l_file (JR/invoke @l_fileVector :jm_get_1 0))
                    (vreset! l_lineNumberReader (JR/jvm-new java.io.LineNumberReader (JR/jvm-new java.io.FileReader (JR/invoke @l_file :jm_getPath_0))))))
                (if (nil? @l_lineNumberReader)
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "No Linux File Data"))))))
            (if (some? @l_lineNumberReader)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OS))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "PCI File Found" this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
                (vreset! l_nextLine (JR/invoke @l_lineNumberReader :jm_readLine_0))
                (JR/jwhile true false (some? @l_nextLine)
                    (if (JR/invoke this :jm_isNextHardware_1 @l_nextLine)
                        (do
                        (JR/jbreak)))
                    (vreset! l_nextLine (JR/invoke @l_lineNumberReader :jm_readLine_0)))
                (JR/jwhile false false (JR/invoke this :jm_isNextHardware_1 @l_nextLine)
                    (vreset! l_componentData (StringMaker/jnew_0))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OS))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Found Hardware Device: ") (JR/s (JR/invoke (JR/fget this :componentInterfaceVector) :jm_size_0))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
                    (JR/invoke @l_componentData :jm_append_1 @l_nextLine)
                    (JR/invoke @l_componentData :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
                    (vreset! l_nextLine (JR/invoke @l_lineNumberReader :jm_readLine_0))
                    (vreset! l_componentType (JR/invoke (JR/scall 'PCComponentFactory :jm_getInstance_0) :jm_getComponentType_1 @l_nextLine))
                    (JR/jwhile true false true
                        (JR/invoke @l_componentData :jm_append_1 @l_nextLine)
                        (JR/invoke @l_componentData :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
                        (vreset! l_nextLine (JR/invoke @l_lineNumberReader :jm_readLine_0))
                        (if (or (nil? @l_nextLine) (JR/invoke this :jm_isNextHardware_1 @l_nextLine))
                            (do
                            (JR/jbreak))))
                    (vreset! l_componentInterface (JR/invoke (JR/scall 'PCComponentFactory :jm_getInstance_0) :jm_getInstance_2 @l_componentType (JR/to-string-of @l_componentData)))
                    (if (some? @l_componentInterface)
                        (do
                        (JR/invoke (JR/fget this :componentInterfaceVector) :jm_add_1 @l_componentInterface)))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OS))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Could not load PCI File" this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))))
            (JR/invoke @l_lineNumberReader :jm_close_0))
            (finally
            (if (some? @l_lineNumberReader)
                (do
                (JR/invoke @l_lineNumberReader :jm_close_0)))))))
(JR/signature 'LinuxHardware :jm_init_2 "Ljava/io/LineNumberReader;Ljava/lang/String;" 'jm_init_2)

    
(defn jm_getMultimedia_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :multimediaInterfaceVector) :jm_get_1 @l_index)))
(JR/signature 'LinuxHardware :jm_getMultimedia_1 "I" 'jm_getMultimedia_1)

    
(defn jm_getBridge_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :bridgeInterfaceVector) :jm_get_1 @l_index)))
(JR/signature 'LinuxHardware :jm_getBridge_1 "I" 'jm_getBridge_1)

    
(defn jm_getCpu_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :cpuInterfaceVector) :jm_get_1 @l_index)))
(JR/signature 'LinuxHardware :jm_getCpu_1 "I" 'jm_getCpu_1)

    
(defn jm_getEthernet_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :ethernetInterfaceVector) :jm_get_1 @l_index)))
(JR/signature 'LinuxHardware :jm_getEthernet_1 "I" 'jm_getEthernet_1)

    
(defn jm_getFireWire_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :fireWireInterfaceVector) :jm_get_1 @l_index)))
(JR/signature 'LinuxHardware :jm_getFireWire_1 "I" 'jm_getFireWire_1)

    
(defn jm_getHardDriveController_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :hardDriveControllerInterfaceVector) :jm_get_1 @l_index)))
(JR/signature 'LinuxHardware :jm_getHardDriveController_1 "I" 'jm_getHardDriveController_1)

    
(defn jm_getHardDrive_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :hardDriveInterfaceVector) :jm_get_1 @l_index)))
(JR/signature 'LinuxHardware :jm_getHardDrive_1 "I" 'jm_getHardDrive_1)

    
(defn jm_getMachineAccessControlAddress_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :macInterfaceVector) :jm_get_1 @l_index)))
(JR/signature 'LinuxHardware :jm_getMachineAccessControlAddress_1 "I" 'jm_getMachineAccessControlAddress_1)

    
(defn jm_getMonitor_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :monitorInterfaceVector) :jm_get_1 @l_index)))
(JR/signature 'LinuxHardware :jm_getMonitor_1 "I" 'jm_getMonitor_1)

    
(defn jm_getUsb_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :usbInterfaceVector) :jm_get_1 @l_index)))
(JR/signature 'LinuxHardware :jm_getUsb_1 "I" 'jm_getUsb_1)

    
(defn jm_getVideo_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :videoInterfaceVector) :jm_get_1 @l_index)))
(JR/signature 'LinuxHardware :jm_getVideo_1 "I" 'jm_getVideo_1)

    
(defn jm_getComponent_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :componentInterfaceVector) :jm_get_1 @l_index)))
(JR/signature 'LinuxHardware :jm_getComponent_1 "I" 'jm_getComponent_1)

    
(defn jm_toString_0 [this]
  (let [ l_hardwareBuffer (volatile! nil) l_size (volatile! nil) l_componentInterface (volatile! nil) l_index (volatile! nil)]
        (vreset! l_hardwareBuffer (StringMaker/jnew_0))
        (vreset! l_size (JR/invoke (JR/fget this :componentInterfaceVector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_componentInterface (JR/invoke (JR/fget this :componentInterfaceVector) :jm_get_1 @l_index))
            (JR/invoke @l_hardwareBuffer :jm_append_1 "Component ")
            (JR/invoke @l_hardwareBuffer :jm_appendint_1 @l_index)
            (JR/invoke @l_hardwareBuffer :jm_append_1 ": \n")
            (JR/invoke @l_hardwareBuffer :jm_append_1 (JR/to-string-of @l_componentInterface))
            (JR/invoke @l_hardwareBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))))
        (JR/to-string-of @l_hardwareBuffer)))

    
(defn jm_compareTo_1 [this p_hardwareInterface]
  (let [ l_hardwareInterface (volatile! p_hardwareInterface)]
        true))
(JR/signature 'LinuxHardware :jm_compareTo_1 "Lorg/allbinary/logic/system/hardware/HardwareInterface;" 'jm_compareTo_1)

    
(defn jm_difference_1 [this p_hardwareInterface]
  (let [ l_hardwareInterface (volatile! p_hardwareInterface)]
        (JR/fget (JR/scall 'StdUtil :jm_getInstance_0) :NULL_TABLE)))
(JR/signature 'LinuxHardware :jm_difference_1 "Lorg/allbinary/logic/system/hardware/HardwareInterface;" 'jm_difference_1)

    
(defn jm_isNextHardware_1 [this p_nextLine]
  (let [ l_nextLine (volatile! p_nextLine) l_index (volatile! nil)](JR/method
        (if (some? @l_nextLine)
            (do
            (vreset! l_index (JR/invoke @l_nextLine :jm_indexOf_1 "Bus"))
            (if (and (>= @l_index 0) (< @l_index 4))
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'LinuxHardware :jm_isNextHardware_1 "Ljava/lang/String;" 'jm_isNextHardware_1)



