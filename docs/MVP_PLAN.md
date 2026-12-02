# Gate Management System — MVP Plan

Separate individual project for factory gate operations. It is not part of BGL-IT Help.

## Goal
Replace manual gate registers with a fast digital system for visitor, employee, vehicle, and material movement at the factory gate.

## MVP scope
1. Visitor entry/exit
   - Visitor name, company, phone, purpose, person/department to meet
   - Photo capture, ID type/number optional
   - Entry time, exit time, badge/pass number
   - QR pass for quick exit scan

2. Employee gate pass
   - Employee ID/name/department lookup
   - Out-pass reason, expected return time
   - Supervisor/HR approval status
   - Late return alert

3. Vehicle and material gate pass
   - Vehicle number, driver name/phone, company
   - Material in/out, challan/invoice number, quantity
   - Store/security verification
   - Photo evidence for material/vehicle

4. Security dashboard
   - Currently inside: visitors, employees out, vehicles inside
   - Overstay alerts
   - Today's entries/exits
   - Search by name, phone, vehicle, pass number

5. Reports
   - Daily visitor report
   - Employee out-pass report
   - Vehicle/material movement report
   - CSV/Excel export
   - Print gate pass

## Roles
- Security Guard: create entry, scan exit, view live list
- Security Supervisor: approve/reject, override, reports
- HR/Admin: employee pass approval, master data
- Store: material verification
- Management: dashboard and reports only

## Recommended stack
- Android app for gate/security use
- Web dashboard for admin/management
- Firebase Auth + Firestore for fast MVP
- QR code pass scanning
- Photo compressed and stored with entry record

## MVP build phases
Phase 1: Visitor entry/exit + QR pass + live inside list
Phase 2: Employee gate pass + approval + late return alert
Phase 3: Vehicle/material pass + reports + print/export

## Decisions needed from Arif
1. Start with visitor module only, or visitor + employee pass together?
2. Gate device: Android phone/tablet at gate?
3. Employee data source: manual entry first, or import employee list?
4. Print pass needed from day one?
