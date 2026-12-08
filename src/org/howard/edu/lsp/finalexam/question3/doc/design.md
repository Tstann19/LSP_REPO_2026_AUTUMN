### Redesign the application to improve its object-oriented structure while preserving its existing functionality. Express your proposed design using CRC (Class–Responsibility–Collaborator) cards. Your CRC cards must identify the classes in your proposed design, their respective responsibilities, and their collaborators. Use the following format for each CRC card:
______

Class: Facility (abstract)
Responsibilities:
  - Store the facility name
  - Declare hourlyRate() so each facility type supplies its own rate
Collaborators:
  - Reservation
  - PricingService
_________

Class: Classroom / ConferenceRoom / Auditorium (extend Facility)
Responsibilities:
  - Return their own hourly rate ($50 / $100 / $250)
Collaborators:
  - Facility (superclass)
_______

Class: Requester
Responsibilities:
  - Hold the requester's name and email
  - Hold the DiscountPolicy for their type (student, faculty, other)
Collaborators:
  - DiscountPolicy
  - Reservation
  - Notifier
______

Class: Reservation
Responsibilities:
  - Hold requester, facility, hours, creation time, and total cost
  - Validate that hours > 0
Collaborators:
  - Requester
  - Facility
  - PricingService
  - ReservationRepository
  - Notifier
_______

Class: DiscountPolicy (interface)
Responsibilities:
  - Declare apply(amount) to adjust a price for a requester type
Collaborators:
  - PricingService
  - Requester

________

Class: StudentDiscount / FacultyDiscount / NoDiscount (implement DiscountPolicy)
Responsibilities:
  - Apply their own discount (50% / 25% off / none)
Collaborators:
  - DiscountPolicy (interface)
________

Class: PricingService
Responsibilities:
  - Compute base cost (facility rate x hours)
  - Apply the requester's discount and round to cents
Collaborators:
  - Reservation
  - Facility
  - Requester
  - DiscountPolicy
______

Class: ReservationService
Responsibilities:
  - Coordinate the workflow: price, save, then notify
  - Notify only after a successful save
Collaborators:
  - Reservation
  - PricingService
  - ReservationRepository
  - Notifier
_________

Class: Notifier (interface)
Responsibilities:
  - Declare reservationConfirmed(reservation) so confirmation channels are interchangeable
Collaborators:
  - ReservationService
  - Reservation

__________

Class: ReservationProcessor
Responsibilities:
  - Store requester, facility, and hours data
  - Determine hourly rate from facility type
  - Apply requester discount
  - Print the confirmation
  - Write the record to file
  - Send the notification
Collaborators:
  - None (everything is hard-coded)

_____

Class: ConsoleNotifier / EmailNotifier (implement Notifier)
Responsibilities:
  - Deliver the confirmation message through their own channel
Collaborators:
  - Reservation
  - Requester

____

Class: ReservationRepository (interface)
Responsibilities:
  - Declare save(reservation) so storage details are hidden
Collaborators:
  - ReservationService
  - Reservation

____

Class: FileReservationRepository (implements ReservationRepository)
Responsibilities:
  - Append reservation records to reservations.txt
  - Report write failures to the caller instead of swallowing them
Collaborators:
  - Reservation