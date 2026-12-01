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
;; package org.allbinary.logic.system.hardware.components.linux

(ns Cpu (:require-macros [JR]))

(JR/register 'Cpu nil '[CpuInterface HardwareComponentInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :CPUFILE nil)
  (JR/fdefault this :cpuHashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :CPUFILE "/proc/cpuinfo")
  this)

    
(defn jinit_1 [this p_filePath]
  (let [ l_filePath (volatile! p_filePath)]
    nil (jinitfields this)
        (JR/invoke this :jm_init_1 @l_filePath))
  this)

(defn jnew_1 [p_filePath ]
  (let [o (JR/alloc 'Cpu)] (jinit_1 o p_filePath) o))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke this :jm_init_1 (JR/fget this :CPUFILE)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'Cpu)] (jinit_0 o) o))

    
(defn jm_init_1 [this p_filePath]
  (let [ l_filePath (volatile! p_filePath) l_lineNumberReader (volatile! nil) l_e (volatile! nil)]
        (vreset! l_lineNumberReader nil)
        (try (do
            (JR/invoke this :jm_init_2 @l_lineNumberReader @l_filePath))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Cpu Data: ") :jm_append_1 (JR/to-string-of this))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'Cpu :jm_init_1 "Ljava/lang/String;" 'jm_init_1)

    
(defn jm_init_2 [this p_lineNumberReader p_filePath]
  (let [ l_lineNumberReader (volatile! p_lineNumberReader) l_filePath (volatile! p_filePath) l_fileReader (volatile! nil) l_fileVector (volatile! nil) l_file (volatile! nil) l_nextLine (volatile! nil) l_index (volatile! nil) l_key (volatile! nil) l_valueIndex (volatile! nil) l_value (volatile! nil)]
        (try (do
            (vreset! l_fileReader (JR/jvm-new java.io.FileReader @l_filePath))
            (vreset! l_lineNumberReader (JR/jvm-new java.io.LineNumberReader @l_fileReader))
            (JR/fset this :cpuHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (if (nil? @l_lineNumberReader)
                (do
                (vreset! l_fileVector (JR/invoke (JR/scall 'SubDirectory :jm_getInstance_0) :jm_search_2 @l_filePath (JR/scall 'AbFile :jm_createAbFile_1 (JR/fget (JR/scall 'FilePathData :jm_getInstance_0) :PATH_START))))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OS))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Cpu File BasicArrayList Size: ") :jm_appendint_1 (JR/invoke @l_fileVector :jm_size_0))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
                (if (not (JR/invoke @l_fileVector :jm_isEmpty_0))
                    (do
                    (vreset! l_file (JR/invoke @l_fileVector :jm_get_1 0))
                    (vreset! l_lineNumberReader (JR/jvm-new java.io.LineNumberReader (JR/jvm-new java.io.FileReader (JR/invoke @l_file :jm_getPath_0))))))))
            (if (some? @l_lineNumberReader)
                (do
                (vreset! l_nextLine (JR/invoke @l_lineNumberReader :jm_readLine_0))
                (JR/jwhile false false (some? @l_nextLine)
                    (vreset! l_index (JR/invoke @l_nextLine :jm_indexOf_1 \:))
                    (if (>= @l_index 0)
                        (do
                        (vreset! l_key (JR/invoke @l_nextLine :jm_substring_2 0 @l_index))
                        (vreset! l_valueIndex (int (JR/unchecked-add @l_index 1)))
                        (vreset! l_value (JR/invoke @l_nextLine :jm_substring_2 @l_valueIndex (JR/slength @l_nextLine)))
                        (if (>= (JR/invoke @l_key :jm_indexOf_1 (JR/to-string-of (JR/sget 'CpuInfo "PROCESSOR"))) 0)
                            (do
                            (JR/invoke (JR/fget this :cpuHashMap) :jm_put_2 (JR/sget 'CpuInfo "PROCESSOR") @l_value)))
                        (if (>= (JR/invoke @l_key :jm_indexOf_1 (JR/to-string-of (JR/sget 'CpuInfo "VENDORID"))) 0)
                            (do
                            (JR/invoke (JR/fget this :cpuHashMap) :jm_put_2 (JR/sget 'CpuInfo "VENDORID") @l_value)))
                        (if (>= (JR/invoke @l_key :jm_indexOf_1 (JR/to-string-of (JR/sget 'CpuInfo "CPUFAMILY"))) 0)
                            (do
                            (JR/invoke (JR/fget this :cpuHashMap) :jm_put_2 (JR/sget 'CpuInfo "CPUFAMILY") @l_value)))
                        (if (>= (JR/invoke @l_key :jm_indexOf_1 (JR/to-string-of (JR/sget 'CpuInfo "MODEL"))) 0)
                            (do
                            (JR/invoke (JR/fget this :cpuHashMap) :jm_put_2 (JR/sget 'CpuInfo "MODEL") @l_value)))
                        (if (>= (JR/invoke @l_key :jm_indexOf_1 (JR/to-string-of (JR/sget 'CpuInfo "MODELNAME"))) 0)
                            (do
                            (JR/invoke (JR/fget this :cpuHashMap) :jm_put_2 (JR/sget 'CpuInfo "MODELNAME") @l_value)))
                        (if (>= (JR/invoke @l_key :jm_indexOf_1 (JR/to-string-of (JR/sget 'CpuInfo "STEPPING"))) 0)
                            (do
                            (JR/invoke (JR/fget this :cpuHashMap) :jm_put_2 (JR/sget 'CpuInfo "STEPPING") @l_value)))
                        (if (>= (JR/invoke @l_key :jm_indexOf_1 (JR/to-string-of (JR/sget 'CpuInfo "CPUMHZ"))) 0)
                            (do
                            (JR/invoke (JR/fget this :cpuHashMap) :jm_put_2 (JR/sget 'CpuInfo "CPUMHZ") @l_value)))
                        (if (>= (JR/invoke @l_key :jm_indexOf_1 (JR/to-string-of (JR/sget 'CpuInfo "CACHESIZE"))) 0)
                            (do
                            (JR/invoke (JR/fget this :cpuHashMap) :jm_put_2 (JR/sget 'CpuInfo "CACHESIZE") @l_value)))))
                    (vreset! l_nextLine (JR/invoke @l_lineNumberReader :jm_readLine_0))))))
            (finally
            (if (some? @l_lineNumberReader)
                (do
                (JR/invoke @l_lineNumberReader :jm_close_0)))))))
(JR/signature 'Cpu :jm_init_2 "Ljava/io/LineNumberReader;Ljava/lang/String;" 'jm_init_2)

    
(defn jm_getProcessor_0 [this]
  (let []
        (JR/invoke (JR/fget this :cpuHashMap) :jm_get_1 (JR/sget 'CpuInfo "PROCESSOR"))))

    
(defn jm_getVendorId_0 [this]
  (let []
        (JR/invoke (JR/fget this :cpuHashMap) :jm_get_1 (JR/sget 'CpuInfo "VENDORID"))))

    
(defn jm_getCpuFamily_0 [this]
  (let []
        (JR/invoke (JR/fget this :cpuHashMap) :jm_get_1 (JR/sget 'CpuInfo "CPUFAMILY"))))

    
(defn jm_getModel_0 [this]
  (let []
        (JR/invoke (JR/fget this :cpuHashMap) :jm_get_1 (JR/sget 'CpuInfo "MODEL"))))

    
(defn jm_getModelName_0 [this]
  (let []
        (JR/invoke (JR/fget this :cpuHashMap) :jm_get_1 (JR/sget 'CpuInfo "MODELNAME"))))

    
(defn jm_getStepping_0 [this]
  (let []
        (JR/invoke (JR/fget this :cpuHashMap) :jm_get_1 (JR/sget 'CpuInfo "STEPPING"))))

    
(defn jm_getCpuSpeed_0 [this]
  (let []
        (JR/invoke (JR/fget this :cpuHashMap) :jm_get_1 (JR/sget 'CpuInfo "CPUMHZ"))))

    
(defn jm_getCacheSize_0 [this]
  (let []
        (JR/invoke (JR/fget this :cpuHashMap) :jm_get_1 (JR/sget 'CpuInfo "CACHESIZE"))))

    
(defn jm_compareTo_1_oLorg_allbinary_logic_system_hardware_components_interfaces_CpuInterface_ [this p_cpuInterface]
  (let [ l_cpuInterface (volatile! p_cpuInterface)]
        true))
(JR/signature 'Cpu :jm_compareTo_1 "Lorg/allbinary/logic/system/hardware/components/interfaces/CpuInterface;" 'jm_compareTo_1_oLorg_allbinary_logic_system_hardware_components_interfaces_CpuInterface_)

(declare jm_compareTo_1_oLorg_allbinary_logic_system_hardware_components_interfaces_CpuInterface_ jm_compareTo_1_oLorg_allbinary_logic_system_hardware_components_interfaces_HardwareComponentInterface_)
(defn jm_compareTo_1 [& jargs]
  (JR/overload "jm_compareTo_1" [["Lorg/allbinary/logic/system/hardware/components/interfaces/CpuInterface;" jm_compareTo_1_oLorg_allbinary_logic_system_hardware_components_interfaces_CpuInterface_]["Lorg/allbinary/logic/system/hardware/components/interfaces/HardwareComponentInterface;" jm_compareTo_1_oLorg_allbinary_logic_system_hardware_components_interfaces_HardwareComponentInterface_]] (rest jargs) jargs))

    
(defn jm_compareTo_1_oLorg_allbinary_logic_system_hardware_components_interfaces_HardwareComponentInterface_ [this p_componentInterface]
  (let [ l_componentInterface (volatile! p_componentInterface)]
        true))
(JR/signature 'Cpu :jm_compareTo_1 "Lorg/allbinary/logic/system/hardware/components/interfaces/HardwareComponentInterface;" 'jm_compareTo_1_oLorg_allbinary_logic_system_hardware_components_interfaces_HardwareComponentInterface_)

    
(defn jm_toString_0 [this]
  (let [ l_commonLabels (volatile! nil) l_commonSeps (volatile! nil) l_stringMaker (volatile! nil)]
        (vreset! l_commonLabels (JR/scall 'CommonLabels :jm_getInstance_0))
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (vreset! l_stringMaker (StringMaker/jnew_0))
        (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 (JR/to-string-of (JR/sget 'CpuInfo "PROCESSOR"))) :jm_append_1 (JR/fget @l_commonLabels :COLON_SEP)) :jm_append_1 (JR/invoke this :jm_getProcessor_0))
        (JR/invoke @l_stringMaker :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 (JR/to-string-of (JR/sget 'CpuInfo "VENDORID"))) :jm_append_1 (JR/fget @l_commonLabels :COLON_SEP)) :jm_append_1 (JR/invoke this :jm_getVendorId_0))
        (JR/invoke @l_stringMaker :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 (JR/to-string-of (JR/sget 'CpuInfo "CPUFAMILY"))) :jm_append_1 (JR/fget @l_commonLabels :COLON_SEP)) :jm_append_1 (JR/invoke this :jm_getCpuFamily_0))
        (JR/invoke @l_stringMaker :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 (JR/to-string-of (JR/sget 'CpuInfo "MODEL"))) :jm_append_1 (JR/fget @l_commonLabels :COLON_SEP)) :jm_append_1 (JR/invoke this :jm_getModel_0))
        (JR/invoke @l_stringMaker :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 (JR/to-string-of (JR/sget 'CpuInfo "MODELNAME"))) :jm_append_1 (JR/fget @l_commonLabels :COLON_SEP)) :jm_append_1 (JR/invoke this :jm_getModelName_0))
        (JR/invoke @l_stringMaker :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 (JR/to-string-of (JR/sget 'CpuInfo "STEPPING"))) :jm_append_1 (JR/fget @l_commonLabels :COLON_SEP)) :jm_append_1 (JR/invoke this :jm_getStepping_0))
        (JR/invoke @l_stringMaker :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 (JR/to-string-of (JR/sget 'CpuInfo "CPUMHZ"))) :jm_append_1 (JR/fget @l_commonLabels :COLON_SEP)) :jm_append_1 (JR/invoke this :jm_getCpuSpeed_0))
        (JR/invoke @l_stringMaker :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 (JR/to-string-of (JR/sget 'CpuInfo "CACHESIZE"))) :jm_append_1 (JR/fget @l_commonLabels :COLON_SEP)) :jm_append_1 (JR/invoke this :jm_getCacheSize_0))
        (JR/to-string-of @l_stringMaker)))



