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

(ns PrintLicenseInitInfo (:require-macros [JR]))

(JR/register 'PrintLicenseInitInfo nil '[])

(def jsv_PATH (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_PATH)
(defn jstatic_set_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PATH v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_PATH "G:\\mnt\\bc\\mydev\\work\\allbinary_src\\licensing\\data\\")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_options]
  (let [ l_options (volatile! p_options)]
    nil (jinitfields this)
        (JR/invoke (JR/scall 'LicenseInitInfoUtil :jm_getInstance_0) :jm_setFilePath_1 (str (JR/s (PrintLicenseInitInfo/jstatic_PATH)) (JR/s (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :INIT_PATH)))))
  this)

(defn jnew_1 [p_options ]
  (let [o (JR/alloc 'PrintLicenseInitInfo)] (jinit_1 o p_options) o))

    
(defn jm_getLicenseInitInfo_0 [this]
  (let [ l_licenseInitInfoUtil (volatile! nil)]
        (vreset! l_licenseInitInfoUtil (JR/scall 'LicenseInitInfoUtil :jm_getInstance_0))
        (if (JR/invoke (JR/scall 'FileFactory :jm_getInstance_0) :jm_isFile_1 (JR/invoke @l_licenseInitInfoUtil :jm_getFilePath_0))
            (do
            (JR/invoke @l_licenseInitInfoUtil :jm_read_0))
            (do
            (JR/println* (str (JR/s "No Licence File at: ") (JR/s (JR/invoke @l_licenseInitInfoUtil :jm_getFilePath_0))))
            (LicenseInitInfo/jnew_0)))))

    
(defn jm_printInitInfo_0 [this]
  (let [ l_licenseInitInfo (volatile! nil) l_list (volatile! nil) l_size (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_licenseInitInfo (JR/invoke this :jm_getLicenseInitInfo_0))
            (JR/println* (str (JR/s "License ID: ") (JR/s (JR/invoke @l_licenseInitInfo :jm_getLicenseId_0))))
            (vreset! l_list (JR/invoke @l_licenseInitInfo :jm_getServerList_0))
            (vreset! l_size (JR/invoke @l_list :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (JR/println* (str (JR/s "Lic Serv: ") (JR/s (JR/invoke @l_list :jm_get_1 @l_index)))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/print* (str (JR/s "Error: ") (JR/s @l_e)))
            (JR/invoke @l_e :jm_printStackTrace_0)) :else (throw jt)))))))

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args) l_initInfo (volatile! nil)]
        (vreset! l_initInfo (PrintLicenseInitInfo/jnew_1 @l_args))
        (JR/invoke @l_initInfo :jm_printInitInfo_0)))



