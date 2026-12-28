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
;; package org.allbinary.logic.system.security.licensing.client

(ns AbeLicenseClient (:require-macros [JR]))

(JR/register 'AbeLicenseClient nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :MINSERVERS 0)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :MINSERVERS 3)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AbeLicenseClient)] (jinit_0 o) o))

    
(defn jm_get_1 [this p_abeClientInformation]
  (let [ l_abeClientInformation p_abeClientInformation l_xmlRpcAbeLicenseClient (volatile! nil) l_abeLicenseInterface (volatile! nil) l_licenseId (volatile! nil) l_servers (volatile! nil) l_isNewLicenseId (volatile! nil) l_isBetterServerList (volatile! nil) l_stringValidationUtil (volatile! nil) l_initInfo (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :GET))
                (vreset! l_xmlRpcAbeLicenseClient (XmlRpcAbeLicenseRetrievalClient/jnew_1 l_abeClientInformation))
                (vreset! l_abeLicenseInterface (JR/invoke @l_xmlRpcAbeLicenseClient :jm_get_1 nil))
                (vreset! l_licenseId (JR/invoke @l_abeLicenseInterface :jm_getLicenseId_0))
                (vreset! l_servers (JR/invoke @l_abeLicenseInterface :jm_getServers_0))
                (vreset! l_isNewLicenseId false)
                (vreset! l_isBetterServerList false)
                (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
                (if (and (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/invoke l_abeClientInformation :jm_getLicenseId_0)) (not (JR/invoke l_abeClientInformation :jm_isSameId_1 @l_licenseId)))
                    (do
                    (vreset! l_isNewLicenseId true)))
                (if (and (>= (JR/invoke @l_servers :jm_size_0) (JR/fget this :MINSERVERS)) (JR/invoke l_abeClientInformation :jm_isLargerOrDifferentServerList_1 @l_servers))
                    (do
                    (vreset! l_isBetterServerList true)))
                (if (or @l_isBetterServerList @l_isNewLicenseId)
                    (do
                    (vreset! l_initInfo (JR/invoke (JR/scall 'LicenseInitInfoUtil :jm_getInstance_0) :jm_read_0))
                    (JR/invoke @l_initInfo :jm_setLicenseId_1 @l_licenseId)
                    (JR/invoke @l_initInfo :jm_setServerList_1 @l_servers)
                    (JR/invoke (JR/scall 'LicenseInitInfoUtil :jm_getInstance_0) :jm_write_1 @l_initInfo)
                    (JR/invoke l_abeClientInformation :jm_init_0)))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :END) this (JR/fget (JR/fget this :commonStrings) :GET))
                (JR/jreturn @l_abeLicenseInterface))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/jthrow @l_e)) :else (throw jt)))))))))
(JR/signature 'AbeLicenseClient :jm_get_1 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;" 'jm_get_1)



