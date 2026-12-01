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
;; package org.allbinary.business.user

(ns UserData (:require-macros [JR]))

(JR/register 'UserData nil '[])

(def jsv_MAXLEN (atom 0))
(def jsv_NAME (atom nil))
(def jsv_USERNAME (atom nil))
(def jsv_PASSWORD (atom nil))
(def jsv_PREFIXNAME (atom nil))
(def jsv_FIRSTNAME (atom nil))
(def jsv_LASTNAME (atom nil))
(def jsv_MIDDLENAME (atom nil))
(def jsv_SUFFIXNAME (atom nil))
(def jsv_COMPANY (atom nil))
(def jsv_POSITIONATCOMPANY (atom nil))
(def jsv_MAINEMAIL (atom nil))
(def jsv_SECONDARYEMAIL (atom nil))
(def jsv_HOMEPHONE (atom nil))
(def jsv_CELLPHONE (atom nil))
(def jsv_WORKPHONE (atom nil))
(def jsv_OTHERCONTACT (atom nil))
(def jsv_ELECTRONICDEVICE (atom nil))
(def jsv_FAX (atom nil))
(def jsv_SECRET (atom nil))
(def jsv_PERMISSIONS (atom nil))
(def jsv_CONFIGURATION (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_MAXLEN [] (JR/ensure-init jclinit-state jclinit) @jsv_MAXLEN)
(defn jstatic_set_MAXLEN [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAXLEN v))
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_USERNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_USERNAME)
(defn jstatic_set_USERNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_USERNAME v))
(defn jstatic_PASSWORD [] (JR/ensure-init jclinit-state jclinit) @jsv_PASSWORD)
(defn jstatic_set_PASSWORD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PASSWORD v))
(defn jstatic_PREFIXNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_PREFIXNAME)
(defn jstatic_set_PREFIXNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PREFIXNAME v))
(defn jstatic_FIRSTNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_FIRSTNAME)
(defn jstatic_set_FIRSTNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FIRSTNAME v))
(defn jstatic_LASTNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_LASTNAME)
(defn jstatic_set_LASTNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LASTNAME v))
(defn jstatic_MIDDLENAME [] (JR/ensure-init jclinit-state jclinit) @jsv_MIDDLENAME)
(defn jstatic_set_MIDDLENAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MIDDLENAME v))
(defn jstatic_SUFFIXNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_SUFFIXNAME)
(defn jstatic_set_SUFFIXNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SUFFIXNAME v))
(defn jstatic_COMPANY [] (JR/ensure-init jclinit-state jclinit) @jsv_COMPANY)
(defn jstatic_set_COMPANY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_COMPANY v))
(defn jstatic_POSITIONATCOMPANY [] (JR/ensure-init jclinit-state jclinit) @jsv_POSITIONATCOMPANY)
(defn jstatic_set_POSITIONATCOMPANY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_POSITIONATCOMPANY v))
(defn jstatic_MAINEMAIL [] (JR/ensure-init jclinit-state jclinit) @jsv_MAINEMAIL)
(defn jstatic_set_MAINEMAIL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAINEMAIL v))
(defn jstatic_SECONDARYEMAIL [] (JR/ensure-init jclinit-state jclinit) @jsv_SECONDARYEMAIL)
(defn jstatic_set_SECONDARYEMAIL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SECONDARYEMAIL v))
(defn jstatic_HOMEPHONE [] (JR/ensure-init jclinit-state jclinit) @jsv_HOMEPHONE)
(defn jstatic_set_HOMEPHONE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_HOMEPHONE v))
(defn jstatic_CELLPHONE [] (JR/ensure-init jclinit-state jclinit) @jsv_CELLPHONE)
(defn jstatic_set_CELLPHONE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CELLPHONE v))
(defn jstatic_WORKPHONE [] (JR/ensure-init jclinit-state jclinit) @jsv_WORKPHONE)
(defn jstatic_set_WORKPHONE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_WORKPHONE v))
(defn jstatic_OTHERCONTACT [] (JR/ensure-init jclinit-state jclinit) @jsv_OTHERCONTACT)
(defn jstatic_set_OTHERCONTACT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_OTHERCONTACT v))
(defn jstatic_ELECTRONICDEVICE [] (JR/ensure-init jclinit-state jclinit) @jsv_ELECTRONICDEVICE)
(defn jstatic_set_ELECTRONICDEVICE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ELECTRONICDEVICE v))
(defn jstatic_FAX [] (JR/ensure-init jclinit-state jclinit) @jsv_FAX)
(defn jstatic_set_FAX [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FAX v))
(defn jstatic_SECRET [] (JR/ensure-init jclinit-state jclinit) @jsv_SECRET)
(defn jstatic_set_SECRET [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SECRET v))
(defn jstatic_PERMISSIONS [] (JR/ensure-init jclinit-state jclinit) @jsv_PERMISSIONS)
(defn jstatic_set_PERMISSIONS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PERMISSIONS v))
(defn jstatic_CONFIGURATION [] (JR/ensure-init jclinit-state jclinit) @jsv_CONFIGURATION)
(defn jstatic_set_CONFIGURATION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CONFIGURATION v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_MAXLEN 250)
    (reset! jsv_NAME "USER_NAME")
    (reset! jsv_USERNAME "CUSTOMER_USER_NAME")
    (reset! jsv_PASSWORD "CUSTOMER_PASSWORD")
    (reset! jsv_PREFIXNAME "CUSTOMER_PREFIX_NAME")
    (reset! jsv_FIRSTNAME "CUSTOMER_FIRST_NAME")
    (reset! jsv_LASTNAME "CUSTOMER_LAST_NAME")
    (reset! jsv_MIDDLENAME "CUSTOMER_MIDDLE_NAME")
    (reset! jsv_SUFFIXNAME "CUSTOMER_SUFFIX_NAME")
    (reset! jsv_COMPANY "CUSTOMER_COMPANY")
    (reset! jsv_POSITIONATCOMPANY "CUSTOMER_POSITION_AT_COMPANY")
    (reset! jsv_MAINEMAIL "CUSTOMER_MAIN_EMAIL")
    (reset! jsv_SECONDARYEMAIL "CUSTOMER_SECONDARY_EMAIL")
    (reset! jsv_HOMEPHONE "CUSTOMER_HOME_PHONE")
    (reset! jsv_CELLPHONE "CUSTOMER_CELL_PHONE")
    (reset! jsv_WORKPHONE "CUSTOMER_WORK_PHONE")
    (reset! jsv_OTHERCONTACT "CUSTOMER_OTHER_CONTACT")
    (reset! jsv_ELECTRONICDEVICE "CUSTOMER_ELECTRONIC_DEVICE")
    (reset! jsv_FAX "CUSTOMER_FAX")
    (reset! jsv_SECRET "CUSTOMER_SECRET")
    (reset! jsv_PERMISSIONS "CUSTOMER_PERMISSIONS")
    (reset! jsv_CONFIGURATION "CUSTOMER_CONFIGURATION")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserData)] (jinit_0 o) o))



