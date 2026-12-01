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
;; package org.allbinary.logic.system.security.licensing

(ns SetLicenseInitInfo (:require-macros [JR]))

(JR/register 'SetLicenseInitInfo nil '[])

(def jsv_stdinput (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_stdinput [] (JR/ensure-init jclinit-state jclinit) @jsv_stdinput)
(defn jstatic_set_stdinput [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_stdinput v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_stdinput (JR/jvm-new java.io.BufferedReader (JR/jvm-new java.io.InputStreamReader java.lang.System/in)))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :vector nil)
    (JR/fset this :vector (BasicArrayListD/jnew_0))
  this)

    
(defn jinit_1 [this p_options]
  (let [ l_options (volatile! p_options) l_index (volatile! nil)]
    nil (jinitfields this)
        (JR/invoke (JR/scall 'LicenseInitInfoUtil :jm_getInstance_0) :jm_setFilePath_1 (str (JR/s (JR/sget 'PrintLicenseInitInfo "PATH")) (JR/s (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :INIT_PATH))))
        (do (vreset! l_index 1)
            (JR/jfor false false (< @l_index (JR/alen @l_options)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke (JR/fget this :vector) :jm_add_1 (JR/aget* @l_options @l_index)))))
  this)

(defn jnew_1 [p_options ]
  (let [o (JR/alloc 'SetLicenseInitInfo)] (jinit_1 o p_options) o))

    
(defn jm_getLicenseInitInfo_0 [this]
  (let [ l_licenseInitInfoUtil (volatile! nil)]
        (vreset! l_licenseInitInfoUtil (JR/scall 'LicenseInitInfoUtil :jm_getInstance_0))
        (if (JR/invoke (JR/scall 'FileFactory :jm_getInstance_0) :jm_isFile_1 (JR/fget @l_licenseInitInfoUtil :INITFILENAME))
            (do
            (JR/invoke @l_licenseInitInfoUtil :jm_read_0))
            (do
            (LicenseInitInfo/jnew_0)))))

    
(defn jm_createNewLicenseInitInfo_1 [this p_licenceServerVector]
  (let [ l_licenceServerVector (volatile! p_licenceServerVector) l_licenseInitInfo (volatile! nil) l_file (volatile! nil) l_reader (volatile! nil) l_lineNumberReader (volatile! nil) l_e (volatile! nil)]
        (try (do
            (if (nil? @l_licenceServerVector)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "null BasicArrayList Passed - Just Make Empty if you want"))))
            (vreset! l_licenseInitInfo (JR/invoke this :jm_getLicenseInitInfo_0))
            (JR/println* "License Serv Example: http://www.dartstatistics.com/LicServ/serverssl.php")
            (JR/invoke @l_licenseInitInfo :jm_clearServers_0)
            (vreset! l_file (JR/jvm-new java.io.File (str (JR/s (JR/sget 'PrintLicenseInitInfo "PATH")) (JR/s "licenseservers.txt"))))
            (vreset! l_reader (JR/jvm-new java.io.FileReader @l_file))
            (vreset! l_lineNumberReader (JR/jvm-new java.io.LineNumberReader @l_reader))
            (JR/jwhile false false (JR/invoke @l_lineNumberReader :jm_ready_0)
                (JR/invoke @l_licenseInitInfo :jm_addServer_1 (JR/invoke @l_lineNumberReader :jm_readLine_0)))
            (JR/invoke (JR/scall 'LicenseInitInfoUtil :jm_getInstance_0) :jm_write_1 @l_licenseInitInfo)
            (JR/invoke (JR/scall 'LicenseInitInfoUtil :jm_getInstance_0) :jm_read_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/print* (str (JR/s "Error: ") (JR/s @l_e)))
            (JR/invoke @l_e :jm_printStackTrace_0)) :else (throw jt)))))))
(JR/signature 'SetLicenseInitInfo :jm_createNewLicenseInitInfo_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_createNewLicenseInitInfo_1)

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args) l_initInfo (volatile! nil)]
        (vreset! l_initInfo (SetLicenseInitInfo/jnew_1 @l_args))
        (JR/invoke @l_initInfo :jm_createNewLicenseInitInfo_1 (BasicArrayListD/jnew_0))))



