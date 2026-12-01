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
;; package org.allbinary.business.user.commerce.inventory.item.download

(ns DownloadableItem (:require-macros [JR]))

(JR/register 'DownloadableItem nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :id nil)
  (JR/fdefault this :basicItemId nil)
  (JR/fdefault this :enabled nil)
  (JR/fdefault this :system nil)
  (JR/fdefault this :platform nil)
  (JR/fdefault this :specialName nil)
  (JR/fdefault this :version nil)
  (JR/fdefault this :changes nil)
  (JR/fdefault this :licenseFile nil)
  (JR/fdefault this :file nil)
  (JR/fdefault this :size nil)
  (JR/fdefault this :validTime nil)
  (JR/fdefault this :retries nil)
  this)

    
(defn jinit_1_oLjava_lang_String_ [this p_id]
  (let [ l_id (volatile! p_id) l_EMPTY_STRING (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_EMPTY_STRING (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (JR/fset this :id (JR/invoke (ProductIdGenerator/jnew_0) :jm_getNext_0))
        (JR/fset this :basicItemId @l_id)
        (JR/fset this :enabled (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :YES))
        (JR/fset this :system "Java")
        (JR/fset this :platform "Android")
        (JR/fset this :specialName @l_EMPTY_STRING)
        (JR/fset this :version @l_EMPTY_STRING)
        (JR/fset this :changes @l_EMPTY_STRING)
        (JR/fset this :licenseFile @l_EMPTY_STRING)
        (JR/fset this :file @l_EMPTY_STRING)
        (JR/fset this :size (JR/s 0))
        (JR/fset this :validTime (JR/s 0))
        (JR/fset this :retries @l_EMPTY_STRING))
  this)

(declare jinit_1_oLjava_lang_String_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljava/lang/String;" jinit_1_oLjava_lang_String_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_id ]
  (let [o (JR/alloc 'DownloadableItem)] (jinit_1 o p_id) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_value (volatile! nil) l_validTime (volatile! nil) l_totalYears (volatile! nil) l_totalMonths (volatile! nil) l_totalDays (volatile! nil) l_totalHours (volatile! nil) l_totalMinutes (volatile! nil) l_totalSeconds (volatile! nil) l_totalTime (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :id (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "ID")))
        (JR/fset this :basicItemId (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'BasicItemData :jm_getInstance_0) :ID)))
        (JR/fset this :enabled (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENABLE)))
        (JR/fset this :system (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "SYSTEM")))
        (JR/fset this :platform (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "PLATFORM")))
        (JR/fset this :specialName (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "SPECIAL_NAME")))
        (JR/fset this :version (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "VERSION")))
        (JR/fset this :changes (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "CHANGES")))
        (JR/fset this :licenseFile (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "LICENSE_FILE")))
        (JR/fset this :file (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "FILE")))
        (vreset! l_value (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "SIZE")))
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_value))
            (do
            (JR/fset this :size (JR/s @l_value)))
            (do
            (JR/fset this :size (long 0))))
        (vreset! l_validTime (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "VALID_TIME")))
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_validTime))
            (do
            (JR/fset this :validTime (JR/s @l_validTime)))
            (do
            (vreset! l_totalYears (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "VALID_TIME_YEARS")))
            (vreset! l_totalMonths (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "VALID_TIME_MONTHS")))
            (vreset! l_totalDays (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "VALID_TIME_DAYS")))
            (vreset! l_totalHours (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "VALID_TIME_HOURS")))
            (vreset! l_totalMinutes (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "VALID_TIME_MINUTES")))
            (vreset! l_totalSeconds (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "VALID_TIME_SECONDS")))
            (vreset! l_totalTime (JR/invoke (JR/scall 'TimeUtil :jm_getInstance_0) :jm_getTotalTime_6 @l_totalYears @l_totalMonths @l_totalDays @l_totalHours @l_totalMinutes @l_totalSeconds))
            (JR/fset this :validTime (long @l_totalTime))))
        (JR/fset this :retries (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "RETRIES"))))
  this)

    
(defn jm_toVector_0 [this]
  (let [ l_calendar (volatile! nil) l_time (volatile! nil) l_values (volatile! nil)]
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0))))
        (vreset! l_values (BasicArrayListD/jnew_0))
        (JR/invoke @l_values :jm_add_1 (JR/invoke this :jm_getId_0))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :basicItemId))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :enabled))
        (JR/invoke @l_values :jm_add_1 (JR/invoke this :jm_getSpecialName_0))
        (JR/invoke @l_values :jm_add_1 (JR/invoke this :jm_getVersion_0))
        (JR/invoke @l_values :jm_add_1 (JR/invoke this :jm_getChanges_0))
        (JR/invoke @l_values :jm_add_1 (JR/invoke this :jm_getSystem_0))
        (JR/invoke @l_values :jm_add_1 (JR/invoke this :jm_getPlatform_0))
        (JR/invoke @l_values :jm_add_1 (JR/invoke this :jm_getLicenseFile_0))
        (JR/invoke @l_values :jm_add_1 (JR/invoke this :jm_getFile_0))
        (JR/invoke @l_values :jm_add_1 (JR/to-string-of (JR/invoke this :jm_getSize_0)))
        (JR/invoke @l_values :jm_add_1 (JR/to-string-of (JR/invoke this :jm_getValidTime_0)))
        (JR/invoke @l_values :jm_add_1 (JR/invoke this :jm_getRetries_0))
        (JR/invoke @l_values :jm_add_1 @l_time)
        (JR/invoke @l_values :jm_add_1 @l_time)
        @l_values))

    
(defn jm_toHashMap_0 [this]
  (let [ l_values (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (vreset! l_values (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'DownloadItemData "ID") (JR/invoke this :jm_getId_0))
        (JR/invoke @l_values :jm_put_2 (JR/fget (JR/scall 'BasicItemData :jm_getInstance_0) :ID) (JR/fget this :basicItemId))
        (JR/invoke @l_values :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENABLE) (JR/fget this :enabled))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'DownloadItemData "SYSTEM") (JR/invoke this :jm_getSystem_0))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'DownloadItemData "PLATFORM") (JR/invoke this :jm_getPlatform_0))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'DownloadItemData "SPECIAL_NAME") (JR/invoke this :jm_getSpecialName_0))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'DownloadItemData "VERSION") (JR/invoke this :jm_getVersion_0))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'DownloadItemData "CHANGES") (JR/invoke this :jm_getChanges_0))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'DownloadItemData "LICENSE_FILE") (JR/invoke this :jm_getLicenseFile_0))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'DownloadItemData "FILE") (JR/invoke this :jm_getFile_0))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'DownloadItemData "SIZE") (JR/to-string-of (JR/invoke this :jm_getSize_0)))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'DownloadItemData "VALID_TIME") (JR/to-string-of (JR/invoke this :jm_getValidTime_0)))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'DownloadItemData "RETRIES") (JR/invoke this :jm_getRetries_0))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
        (JR/invoke @l_values :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED) @l_time)
        @l_values))

    
(defn jm_getId_0 [this]
  (let []
        (JR/fget this :id)))

    
(defn jm_getSystem_0 [this]
  (let []
        (JR/fget this :system)))

    
(defn jm_getPlatform_0 [this]
  (let []
        (JR/fget this :platform)))

    
(defn jm_getSpecialName_0 [this]
  (let []
        (JR/fget this :specialName)))

    
(defn jm_getVersion_0 [this]
  (let []
        (JR/fget this :version)))

    
(defn jm_getChanges_0 [this]
  (let []
        (JR/fget this :changes)))

    
(defn jm_getLicenseFile_0 [this]
  (let []
        (JR/fget this :licenseFile)))

    
(defn jm_getFile_0 [this]
  (let []
        (JR/fget this :file)))

    
(defn jm_getSize_0 [this]
  (let []
        (JR/fget this :size)))

    
(defn jm_getValidTime_0 [this]
  (let []
        (JR/fget this :validTime)))

    
(defn jm_getRetries_0 [this]
  (let []
        (JR/fget this :retries)))



