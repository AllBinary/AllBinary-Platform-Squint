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

(ns AbeClientLicense (:require-macros [JR]))

(JR/register 'AbeClientLicense nil '[AbeLicenseInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :hashtable nil)
  (JR/fdefault this :id nil)
  (JR/fdefault this :servers nil)
  (JR/fdefault this :special nil)
  (JR/fdefault this :licenseType nil)
  this)

    
(defn jinit_1 [this p_hashtable]
  (let [ l_hashtable (volatile! p_hashtable) l_abeClientInformationData (volatile! nil) l_keyValue (volatile! nil) l_vector (volatile! nil) l_size (volatile! nil) l_index (volatile! nil) l_stringUtil (volatile! nil) l_licenseTypeString (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :hashtable (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
        (vreset! l_abeClientInformationData (JR/scall 'AbeClientInformationData :jm_getInstance_0))
        (vreset! l_keyValue (JR/invoke @l_hashtable :jm_get_1 (JR/fget @l_abeClientInformationData :KEY)))
        (if (some? @l_keyValue)
            (do
            (if (string? @l_keyValue)
                (do
                (JR/invoke (JR/fget this :hashtable) :jm_put_2 (JR/fget @l_abeClientInformationData :KEY) @l_keyValue)))))
        (JR/fset this :id (JR/invoke @l_hashtable :jm_get_1 (JR/fget @l_abeClientInformationData :LICENSEID)))
        (vreset! l_vector (JR/invoke @l_hashtable :jm_get_1 (JR/fget @l_abeClientInformationData :LICENSESERVERS)))
        (JR/fset this :servers (BasicArrayListD/jnew_0))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/invoke (JR/fget this :servers) :jm_add_1 (JR/invoke @l_vector :jm_get_1 @l_index))))
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (JR/invoke this :jm_setSpecial_1 (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashtable :jm_get_1 (JR/fget @l_abeClientInformationData :SPECIAL))))
        (vreset! l_licenseTypeString (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashtable :jm_get_1 (JR/fget @l_abeClientInformationData :LICENSE_TYPE))))
        (JR/fset this :licenseType (JR/invoke (JR/scall 'LicenseTypeFactory :jm_getInstance_0) :jm_getInstance_1 @l_licenseTypeString)))
  this)

(defn jnew_1 [p_hashtable ]
  (let [o (JR/alloc 'AbeClientLicense)] (jinit_1 o p_hashtable) o))

    
(defn jm_hasRequiredKeys_1 [p_resultHashtable]
  (let [this nil l_resultHashtable (volatile! p_resultHashtable) l_abeClientInformationData (volatile! nil)]
        (vreset! l_abeClientInformationData (JR/scall 'AbeClientInformationData :jm_getInstance_0))
        (if (and (and (and (JR/invoke @l_resultHashtable :jm_containsKey_1 (JR/fget @l_abeClientInformationData :LICENSEID)) (JR/invoke @l_resultHashtable :jm_containsKey_1 (JR/fget @l_abeClientInformationData :LICENSESERVERS))) (JR/invoke @l_resultHashtable :jm_containsKey_1 (JR/fget @l_abeClientInformationData :KEY))) (JR/invoke @l_resultHashtable :jm_containsKey_1 (JR/fget @l_abeClientInformationData :LICENSE_TYPE)))
            (do
            true)
            (do
            false))))

    
(defn jm_hasKey_0 [this]
  (let []
        (JR/invoke this :jm_isValid_0)))

    
(defn jm_getKey_1 [this p_keyName]
  (let [ l_keyName (volatile! p_keyName)]
        (JR/invoke (JR/fget this :hashtable) :jm_get_1 @l_keyName)))
(JR/signature 'AbeClientLicense :jm_getKey_1 "Ljava/lang/String;" 'jm_getKey_1)

    
(defn jm_getLicenseId_0 [this]
  (let []
        (JR/fget this :id)))

    
(defn jm_getServers_0 [this]
  (let []
        (JR/fget this :servers)))

    
(defn jm_isValid_0 [this]
  (let [ l_stringValidationUtil (volatile! nil)](JR/method
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/invoke this :jm_getKey_1 (JR/fget (JR/scall 'AbeClientInformationData :jm_getInstance_0) :KEY))))
            (do
            (JR/jreturn true)))
        false)))

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_BREAK (volatile! nil) l_serverVector (volatile! nil) l_size (volatile! nil) l_nextServerString (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_BREAK "<br/>")
        (JR/invoke @l_stringBuffer :jm_append_1 "License Id: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getLicenseId_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_BREAK)
        (JR/invoke @l_stringBuffer :jm_append_1 "Is Valid: ")
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke this :jm_isValid_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_BREAK)
        (JR/invoke @l_stringBuffer :jm_append_1 "Keys: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget this :hashtable)))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_BREAK)
        (vreset! l_serverVector (JR/invoke this :jm_getServers_0))
        (vreset! l_size (JR/invoke @l_serverVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nextServerString (JR/invoke @l_serverVector :jm_get_1 @l_index))
            (JR/invoke @l_stringBuffer :jm_append_1 "Server: ")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_nextServerString)
            (JR/invoke @l_stringBuffer :jm_append_1 @l_BREAK)))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_setSpecial_1 [this p_special]
  (let [ l_special (volatile! p_special)]
        (JR/fset this :special @l_special)))
(JR/signature 'AbeClientLicense :jm_setSpecial_1 "Ljava/lang/String;" 'jm_setSpecial_1)

    
(defn jm_getSpecial_0 [this]
  (let []
        (JR/fget this :special)))

    
(defn jm_getLicenseType_0 [this]
  (let []
        (JR/fget this :licenseType)))



